package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.LeadActivityResponse;
import com.DM.CRM.dto.responseDto.LeadResponse;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.Lead;
import com.DM.CRM.entity.LeadActivity;
import com.DM.CRM.entity.PipelineStage;
import com.DM.CRM.entity.User;
import com.DM.CRM.enums.StageKind;
import com.DM.CRM.repository.CampaignRepository;
import com.DM.CRM.repository.ClientRepository;
import com.DM.CRM.repository.PipelineStageRepository;
import com.DM.CRM.repository.UserRepository;
import com.DM.CRM.util.DateTimeUtil;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for leads and their timeline.
 * Lists use one query per kind of data (clients, campaigns, stages, users), never one per row.
 */
@Component
public class LeadMapper {

    private final ClientRepository clientRepository;
    private final CampaignRepository campaignRepository;
    private final PipelineStageRepository stageRepository;
    private final UserRepository userRepository;

    public LeadMapper(ClientRepository clientRepository,
                      CampaignRepository campaignRepository,
                      PipelineStageRepository stageRepository,
                      UserRepository userRepository) {
        this.clientRepository = clientRepository;
        this.campaignRepository = campaignRepository;
        this.stageRepository = stageRepository;
        this.userRepository = userRepository;
    }

    public LeadResponse toResponse(Lead lead) {
        return toResponses(List.of(lead)).get(0);
    }

    public List<LeadResponse> toResponses(List<Lead> leads) {
        if (leads.isEmpty()) {
            return new ArrayList<>();
        }
        Set<Long> clientIds = new HashSet<>();
        Set<Long> campaignIds = new HashSet<>();
        Set<Long> userIds = new HashSet<>();
        for (Lead lead : leads) {
            clientIds.add(lead.getClientId());
            if (lead.getCampaignId() != null) {
                campaignIds.add(lead.getCampaignId());
            }
            if (lead.getOwnerUserId() != null) {
                userIds.add(lead.getOwnerUserId());
            }
        }
        Map<Long, String> clientNames = new HashMap<>();
        for (Client client : clientRepository.findAllById(clientIds)) {
            clientNames.put(client.getId(), client.getName());
        }
        Map<Long, String> campaignNames = new HashMap<>();
        if (!campaignIds.isEmpty()) {
            for (Campaign campaign : campaignRepository.findAllById(campaignIds)) {
                campaignNames.put(campaign.getId(), campaign.getName());
            }
        }
        Map<Long, PipelineStage> stages = new HashMap<>();
        for (PipelineStage stage : stageRepository.findAll()) {
            stages.put(stage.getId(), stage);
        }
        Map<Long, String> ownerNames = userNames(userIds);

        LocalDate today = DateTimeUtil.today();
        List<LeadResponse> result = new ArrayList<>();
        for (Lead lead : leads) {
            PipelineStage stage = stages.get(lead.getStageId());
            StageKind kind = stage == null ? StageKind.OPEN : stage.getKind();
            boolean overdue = kind == StageKind.OPEN && lead.getNextFollowUpDate() != null
                    && lead.getNextFollowUpDate().isBefore(today);
            result.add(new LeadResponse(
                    lead.getId(),
                    lead.getClientId(),
                    clientNames.get(lead.getClientId()),
                    lead.getCampaignId(),
                    campaignNames.get(lead.getCampaignId()),
                    lead.getName(),
                    lead.getPhone(),
                    lead.getEmail(),
                    lead.getCity(),
                    lead.getSource(),
                    lead.getSource().getLabel(),
                    lead.getStageId(),
                    stage == null ? null : stage.getName(),
                    kind,
                    lead.getOwnerUserId(),
                    ownerNames.get(lead.getOwnerUserId()),
                    lead.getScore(),
                    lead.getAttempts(),
                    lead.getContactCount(),
                    lead.isInterested(),
                    lead.getNextFollowUpDate(),
                    overdue,
                    lead.getLastActivityAt(),
                    lead.getReceivedAt(),
                    lead.isTest(),
                    lead.getNotes(),
                    lead.getLostReason(),
                    lead.getCreatedAt(),
                    lead.getUpdatedAt()));
        }
        return result;
    }

    public List<LeadActivityResponse> toActivityResponses(List<LeadActivity> activities) {
        Set<Long> userIds = new HashSet<>();
        for (LeadActivity activity : activities) {
            if (activity.getCreatedBy() != null) {
                userIds.add(activity.getCreatedBy());
            }
        }
        Map<Long, String> names = userNames(userIds);
        List<LeadActivityResponse> result = new ArrayList<>();
        for (LeadActivity activity : activities) {
            result.add(new LeadActivityResponse(
                    activity.getId(),
                    activity.getType(),
                    activity.getType().getLabel(),
                    activity.getOutcome(),
                    activity.getOutcome() == null ? null : activity.getOutcome().getLabel(),
                    activity.getNote(),
                    activity.getNextFollowUpDate(),
                    activity.getCreatedBy(),
                    activity.getCreatedBy() == null ? "System" : names.getOrDefault(activity.getCreatedBy(), "Unknown"),
                    activity.getCreatedAt()));
        }
        return result;
    }

    private Map<Long, String> userNames(Set<Long> userIds) {
        Map<Long, String> names = new HashMap<>();
        if (!userIds.isEmpty()) {
            for (User user : userRepository.findAllById(userIds)) {
                names.put(user.getId(), user.getFullName());
            }
        }
        return names;
    }
}
