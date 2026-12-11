package com.DM.CRM.ai;

import com.DM.CRM.dto.responseDto.MetricsSummaryResponse;
import com.DM.CRM.dto.responseDto.ReportRowResponse;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.exception.NotFoundException;
import com.DM.CRM.exception.ValidationException;
import com.DM.CRM.mapper.ReportMapper;
import com.DM.CRM.repository.CampaignRepository;
import com.DM.CRM.repository.ReportQueryRepository;
import com.DM.CRM.security.ClientAccessService;
import com.DM.CRM.security.ClientScope;
import com.DM.CRM.security.ClientScopeResolver;
import com.DM.CRM.security.CurrentUserService;
import com.DM.CRM.util.DateTimeUtil;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Prepares the numbers the AI may see. The browser never sends numbers; they are read here with the caller's client scope,
 * so the AI can only talk about clients the user may open. It uses the same queries as the Reports screen (ReportQueryRepository),
 * so the AI and the report always agree. Campaign notes are NOT included (free text could carry instructions).
 */
@Component
public class AiContextBuilder {

    private static final int DEFAULT_DAYS = 30;
    private static final int MAX_DAYS = 366;
    private static final int MAX_CAMPAIGNS = 15;

    private final ClientScopeResolver clientScopeResolver;
    private final ClientAccessService clientAccessService;
    private final CurrentUserService currentUserService;
    private final CampaignRepository campaignRepository;
    private final ReportQueryRepository reportQueryRepository;
    private final ReportMapper reportMapper;

    public AiContextBuilder(ClientScopeResolver clientScopeResolver,
                            ClientAccessService clientAccessService,
                            CurrentUserService currentUserService,
                            CampaignRepository campaignRepository,
                            ReportQueryRepository reportQueryRepository,
                            ReportMapper reportMapper) {
        this.clientScopeResolver = clientScopeResolver;
        this.clientAccessService = clientAccessService;
        this.currentUserService = currentUserService;
        this.campaignRepository = campaignRepository;
        this.reportQueryRepository = reportQueryRepository;
        this.reportMapper = reportMapper;
    }

    public AiContext build(Long clientId, Long campaignId, java.time.LocalDate from, java.time.LocalDate to) {
        ClientScope scope = clientScopeResolver.resolve(clientId);
        Campaign focus = campaignId == null ? null : findCampaign(campaignId, clientId);

        java.time.LocalDate end = to == null ? DateTimeUtil.today() : to;
        java.time.LocalDate start = from == null ? end.minusDays(DEFAULT_DAYS - 1L) : from;
        if (start.isAfter(end)) {
            throw new ValidationException("'from' cannot be after 'to'");
        }
        if (DateTimeUtil.daysBetween(start, end) >= MAX_DAYS) {
            throw new ValidationException("Choose a period of at most " + MAX_DAYS + " days");
        }

        boolean all = scope.allClients();
        MetricsSummaryResponse totals = reportMapper.toSummary(
                reportQueryRepository.totals(all, scope.ids(), campaignId, start, end));
        List<ReportRowResponse> rows = reportMapper.toCampaignRows(
                reportQueryRepository.perCampaign(all, scope.ids(), campaignId, start, end));
        if (rows.size() > MAX_CAMPAIGNS) {
            rows = rows.subList(0, MAX_CAMPAIGNS);
        }

        Set<Long> ids = new HashSet<>();
        for (ReportRowResponse row : rows) {
            ids.add(row.id());
        }
        Map<Long, Campaign> campaigns = new HashMap<>();
        Set<Long> clientIds = new HashSet<>();
        if (!ids.isEmpty()) {
            for (Campaign campaign : campaignRepository.findAllById(ids)) {
                campaigns.put(campaign.getId(), campaign);
                clientIds.add(campaign.getClientId());
            }
        }
        Map<Long, String> clientNames = reportMapper.clientNames(clientIds);

        List<AiCampaignLine> lines = new ArrayList<>();
        for (ReportRowResponse row : rows) {
            Campaign campaign = campaigns.get(row.id());
            if (campaign == null) {
                continue;
            }
            lines.add(new AiCampaignLine(
                    row.name(),
                    clientNames.get(campaign.getClientId()),
                    campaign.getPlatform().getLabel(),
                    campaign.getStatus().getLabel(),
                    MoneyUtil.round(campaign.getBudget()),
                    row.spend(), row.impressions(), row.clicks(), row.leads(), row.conversions(),
                    row.ctr(), row.cpc(), row.costPerLead(), row.conversionRate()));
        }

        String label = focus != null ? focus.getName()
                : clientId != null ? clientNames.getOrDefault(clientId, reportMapper.clientNames(List.of(clientId)).get(clientId))
                : "All clients";
        return new AiContext(label == null ? "All clients" : label, start, end, totals, lines);
    }

    private Campaign findCampaign(Long campaignId, Long clientId) {
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new NotFoundException("Campaign not found"));
        clientAccessService.assertCanAccess(campaign.getClientId());
        if (currentUserService.getRole().isClientRole() && campaign.getStatus() == CampaignStatus.DRAFT) {
            throw new NotFoundException("Campaign not found");
        }
        if (clientId != null && !clientId.equals(campaign.getClientId())) {
            throw new ValidationException("This campaign does not belong to the chosen client");
        }
        return campaign;
    }
}