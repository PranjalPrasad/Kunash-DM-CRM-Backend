package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.CampaignCreativeResponse;
import com.DM.CRM.dto.responseDto.CampaignMetricResponse;
import com.DM.CRM.dto.responseDto.CampaignResponse;
import com.DM.CRM.dto.responseDto.MetricsSummaryResponse;
import com.DM.CRM.entity.AdAccount;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.entity.CampaignCreative;
import com.DM.CRM.entity.CampaignMetric;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.Creative;
import com.DM.CRM.entity.User;
import com.DM.CRM.repository.AdAccountRepository;
import com.DM.CRM.repository.CampaignCreativeRepository;
import com.DM.CRM.repository.CampaignMetricRepository;
import com.DM.CRM.repository.ClientRepository;
import com.DM.CRM.repository.CreativeRepository;
import com.DM.CRM.repository.UserRepository;
import com.DM.CRM.util.MetricsMath;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for campaigns, their creatives and their daily metrics.
 * Lists use one query per kind of data (clients, users, ad accounts, totals), never one per row.
 */
@Component
public class CampaignMapper {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final AdAccountRepository adAccountRepository;
    private final CampaignCreativeRepository campaignCreativeRepository;
    private final CreativeRepository creativeRepository;
    private final CampaignMetricRepository metricRepository;

    public CampaignMapper(ClientRepository clientRepository,
                          UserRepository userRepository,
                          AdAccountRepository adAccountRepository,
                          CampaignCreativeRepository campaignCreativeRepository,
                          CreativeRepository creativeRepository,
                          CampaignMetricRepository metricRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
        this.adAccountRepository = adAccountRepository;
        this.campaignCreativeRepository = campaignCreativeRepository;
        this.creativeRepository = creativeRepository;
        this.metricRepository = metricRepository;
    }

    // ---------------- campaigns

    public CampaignResponse toResponse(Campaign campaign) {
        return toResponses(List.of(campaign)).get(0);
    }

    public List<CampaignResponse> toResponses(List<Campaign> campaigns) {
        if (campaigns.isEmpty()) {
            return new ArrayList<>();
        }
        Set<Long> campaignIds = new HashSet<>();
        Set<Long> clientIds = new HashSet<>();
        Set<Long> userIds = new HashSet<>();
        Set<Long> adAccountIds = new HashSet<>();
        for (Campaign campaign : campaigns) {
            campaignIds.add(campaign.getId());
            clientIds.add(campaign.getClientId());
            if (campaign.getOwnerUserId() != null) {
                userIds.add(campaign.getOwnerUserId());
            }
            if (campaign.getAdAccountId() != null) {
                adAccountIds.add(campaign.getAdAccountId());
            }
        }
        Map<Long, String> clientNames = new HashMap<>();
        for (Client client : clientRepository.findAllById(clientIds)) {
            clientNames.put(client.getId(), client.getName());
        }
        Map<Long, String> ownerNames = new HashMap<>();
        if (!userIds.isEmpty()) {
            for (User user : userRepository.findAllById(userIds)) {
                ownerNames.put(user.getId(), user.getFullName());
            }
        }
        Map<Long, String> adAccountNames = new HashMap<>();
        if (!adAccountIds.isEmpty()) {
            for (AdAccount account : adAccountRepository.findAllById(adAccountIds)) {
                adAccountNames.put(account.getId(), account.getName());
            }
        }
        Map<Long, Integer> creativeCounts = new HashMap<>();
        for (Object[] row : campaignCreativeRepository.countPerCampaign(campaignIds)) {
            creativeCounts.put(((Number) row[0]).longValue(), ((Number) row[1]).intValue());
        }
        Map<Long, Object[]> totals = new HashMap<>();
        for (Object[] row : metricRepository.totalsPerCampaign(campaignIds)) {
            totals.put(((Number) row[0]).longValue(), row);
        }

        List<CampaignResponse> result = new ArrayList<>();
        for (Campaign campaign : campaigns) {
            Object[] row = totals.get(campaign.getId());
            BigDecimal spend = row == null ? MoneyUtil.ZERO : money(row[1]);
            long impressions = row == null ? 0 : whole(row[2]);
            long clicks = row == null ? 0 : whole(row[3]);
            long leads = row == null ? 0 : whole(row[4]);
            result.add(new CampaignResponse(
                    campaign.getId(),
                    campaign.getClientId(),
                    clientNames.get(campaign.getClientId()),
                    campaign.getName(),
                    campaign.getPlatform(),
                    campaign.getPlatform().getLabel(),
                    campaign.getObjective(),
                    campaign.getStatus(),
                    campaign.getStatus().getLabel(),
                    campaign.getBudget(),
                    campaign.getStartDate(),
                    campaign.getEndDate(),
                    campaign.getOwnerUserId(),
                    ownerNames.get(campaign.getOwnerUserId()),
                    campaign.getAdAccountId(),
                    adAccountNames.get(campaign.getAdAccountId()),
                    campaign.getExternalCampaignId(),
                    campaign.getNotes(),
                    creativeCounts.getOrDefault(campaign.getId(), 0),
                    MoneyUtil.round(spend),
                    impressions,
                    clicks,
                    leads,
                    MetricsMath.ctr(clicks, impressions),
                    MetricsMath.costPerLead(spend, leads),
                    campaign.getDecidedByName(),
                    campaign.getDecidedAt(),
                    campaign.getPublishedAt(),
                    campaign.getCreatedAt(),
                    campaign.getUpdatedAt()));
        }
        return result;
    }

    // ---------------- creatives of a campaign

    public List<CampaignCreativeResponse> toCreativeResponses(Long campaignId) {
        List<CampaignCreative> links = campaignCreativeRepository.findByCampaignId(campaignId);
        Set<Long> creativeIds = new HashSet<>();
        for (CampaignCreative link : links) {
            creativeIds.add(link.getCreativeId());
        }
        Map<Long, Creative> creatives = new HashMap<>();
        if (!creativeIds.isEmpty()) {
            for (Creative creative : creativeRepository.findAllById(creativeIds)) {
                creatives.put(creative.getId(), creative);
            }
        }
        List<CampaignCreativeResponse> result = new ArrayList<>();
        for (CampaignCreative link : links) {
            Creative creative = creatives.get(link.getCreativeId());
            if (creative == null) {
                continue;
            }
            result.add(new CampaignCreativeResponse(
                    creative.getId(),
                    creative.getTitle(),
                    creative.getFormat().getLabel(),
                    creative.getCurrentVersion(),
                    creative.getStatus(),
                    creative.getStatus().getLabel()));
        }
        return result;
    }

    // ---------------- metrics

    public MetricsSummaryResponse summarize(List<CampaignMetric> rows) {
        BigDecimal spend = MoneyUtil.ZERO;
        long impressions = 0;
        long clicks = 0;
        long leads = 0;
        long conversions = 0;
        for (CampaignMetric row : rows) {
            spend = MoneyUtil.add(spend, row.getSpend());
            impressions += row.getImpressions();
            clicks += row.getClicks();
            leads += row.getLeads();
            conversions += row.getConversions();
        }
        return new MetricsSummaryResponse(
                spend,
                impressions,
                clicks,
                leads,
                conversions,
                MetricsMath.ctr(clicks, impressions),
                MetricsMath.cpc(spend, clicks),
                MetricsMath.costPerLead(spend, leads),
                MetricsMath.conversionRate(conversions, clicks));
    }

    public CampaignMetricResponse toMetricResponse(CampaignMetric row) {
        return new CampaignMetricResponse(
                row.getMetricDate(),
                MoneyUtil.round(row.getSpend()),
                row.getImpressions(),
                row.getReach(),
                row.getClicks(),
                row.getLeads(),
                row.getConversions(),
                MetricsMath.ctr(row.getClicks(), row.getImpressions()),
                MetricsMath.costPerLead(row.getSpend(), row.getLeads()),
                row.getSource());
    }

    public List<CampaignMetricResponse> toMetricResponses(List<CampaignMetric> rows) {
        List<CampaignMetricResponse> result = new ArrayList<>();
        for (CampaignMetric row : rows) {
            result.add(toMetricResponse(row));
        }
        return result;
    }

    // ---------------- helpers

    private static BigDecimal money(Object value) {
        if (value instanceof BigDecimal decimal) {
            return decimal;
        }
        return value == null ? MoneyUtil.ZERO : new BigDecimal(value.toString());
    }

    private static long whole(Object value) {
        return value == null ? 0 : ((Number) value).longValue();
    }
}
