package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.ExperimentResponse;
import com.DM.CRM.dto.responseDto.ExperimentVariantResponse;
import com.DM.CRM.dto.responseDto.LearningResponse;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.entity.Creative;
import com.DM.CRM.entity.Experiment;
import com.DM.CRM.entity.ExperimentVariant;
import com.DM.CRM.entity.Learning;
import com.DM.CRM.entity.User;
import com.DM.CRM.repository.CampaignRepository;
import com.DM.CRM.repository.CreativeRepository;
import com.DM.CRM.repository.ExperimentVariantRepository;
import com.DM.CRM.repository.UserRepository;
import com.DM.CRM.util.MetricsMath;
import com.DM.CRM.util.MoneyUtil;
import com.DM.CRM.util.WinnerSuggester;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Entity to response, written by hand, for experiments (with variants and the suggested winner) and learnings.
 */
@Component
public class ExperimentMapper {

    private final ExperimentVariantRepository variantRepository;
    private final CampaignRepository campaignRepository;
    private final CreativeRepository creativeRepository;
    private final UserRepository userRepository;

    public ExperimentMapper(ExperimentVariantRepository variantRepository,
                            CampaignRepository campaignRepository,
                            CreativeRepository creativeRepository,
                            UserRepository userRepository) {
        this.variantRepository = variantRepository;
        this.campaignRepository = campaignRepository;
        this.creativeRepository = creativeRepository;
        this.userRepository = userRepository;
    }

    // ---------------- experiments

    public ExperimentResponse toResponse(Experiment experiment) {
        return toResponses(List.of(experiment)).get(0);
    }

    public List<ExperimentResponse> toResponses(List<Experiment> experiments) {
        if (experiments.isEmpty()) {
            return new ArrayList<>();
        }
        Set<Long> experimentIds = new HashSet<>();
        Set<Long> campaignIds = new HashSet<>();
        for (Experiment experiment : experiments) {
            experimentIds.add(experiment.getId());
            campaignIds.add(experiment.getCampaignId());
        }
        Map<Long, String> campaignNames = campaignNames(campaignIds);

        Map<Long, List<ExperimentVariant>> variantsByExperiment = new HashMap<>();
        Set<Long> creativeIds = new HashSet<>();
        for (ExperimentVariant variant : variantRepository.findByExperimentIdInOrderByIdAsc(experimentIds)) {
            variantsByExperiment.computeIfAbsent(variant.getExperimentId(), key -> new ArrayList<>()).add(variant);
            if (variant.getCreativeId() != null) {
                creativeIds.add(variant.getCreativeId());
            }
        }
        Map<Long, String> creativeTitles = new HashMap<>();
        if (!creativeIds.isEmpty()) {
            for (Creative creative : creativeRepository.findAllById(creativeIds)) {
                creativeTitles.put(creative.getId(), creative.getTitle());
            }
        }

        List<ExperimentResponse> result = new ArrayList<>();
        for (Experiment experiment : experiments) {
            List<ExperimentVariant> variants = variantsByExperiment.getOrDefault(experiment.getId(), new ArrayList<>());
            List<ExperimentVariantResponse> variantResponses = new ArrayList<>();
            for (ExperimentVariant variant : variants) {
                variantResponses.add(toVariantResponse(variant, creativeTitles.get(variant.getCreativeId()),
                        variant.getId().equals(experiment.getWinnerVariantId())));
            }
            Optional<Long> suggested = WinnerSuggester.suggest(variants);
            result.add(new ExperimentResponse(
                    experiment.getId(),
                    experiment.getClientId(),
                    experiment.getCampaignId(),
                    campaignNames.get(experiment.getCampaignId()),
                    experiment.getName(),
                    experiment.getHypothesis(),
                    experiment.getVariableName(),
                    experiment.getStatus(),
                    experiment.getStatus().getLabel(),
                    experiment.getWinnerVariantId(),
                    suggested.orElse(null),
                    experiment.getStartedOn(),
                    experiment.getEndedOn(),
                    variantResponses));
        }
        return result;
    }

    private ExperimentVariantResponse toVariantResponse(ExperimentVariant variant, String creativeTitle, boolean winner) {
        return new ExperimentVariantResponse(
                variant.getId(),
                variant.getLabel(),
                variant.getCreativeId(),
                creativeTitle,
                MoneyUtil.round(variant.getSpend()),
                variant.getImpressions(),
                variant.getClicks(),
                variant.getLeads(),
                variant.getConversions(),
                MetricsMath.ctr(variant.getClicks(), variant.getImpressions()),
                MetricsMath.cpc(variant.getSpend(), variant.getClicks()),
                MetricsMath.costPerLead(variant.getSpend(), variant.getLeads()),
                MetricsMath.conversionRate(variant.getConversions(), variant.getClicks()),
                winner);
    }

    // ---------------- learnings

    public LearningResponse toLearningResponse(Learning learning) {
        return toLearningResponses(List.of(learning)).get(0);
    }

    public List<LearningResponse> toLearningResponses(List<Learning> learnings) {
        Set<Long> userIds = new HashSet<>();
        Set<Long> campaignIds = new HashSet<>();
        for (Learning learning : learnings) {
            if (learning.getCreatedBy() != null) {
                userIds.add(learning.getCreatedBy());
            }
            if (learning.getCampaignId() != null) {
                campaignIds.add(learning.getCampaignId());
            }
        }
        Map<Long, String> userNames = new HashMap<>();
        if (!userIds.isEmpty()) {
            for (User user : userRepository.findAllById(userIds)) {
                userNames.put(user.getId(), user.getFullName());
            }
        }
        Map<Long, String> campaignNames = campaignNames(campaignIds);
        List<LearningResponse> result = new ArrayList<>();
        for (Learning learning : learnings) {
            result.add(new LearningResponse(
                    learning.getId(),
                    learning.getClientId(),
                    learning.getCampaignId(),
                    campaignNames.get(learning.getCampaignId()),
                    learning.getExperimentId(),
                    learning.getText(),
                    learning.getCreatedBy() == null ? "System" : userNames.getOrDefault(learning.getCreatedBy(), "Unknown"),
                    learning.getCreatedAt()));
        }
        return result;
    }

    // ---------------- helpers

    private Map<Long, String> campaignNames(Set<Long> campaignIds) {
        Map<Long, String> names = new HashMap<>();
        if (!campaignIds.isEmpty()) {
            for (Campaign campaign : campaignRepository.findAllById(campaignIds)) {
                names.put(campaign.getId(), campaign.getName());
            }
        }
        return names;
    }
}
