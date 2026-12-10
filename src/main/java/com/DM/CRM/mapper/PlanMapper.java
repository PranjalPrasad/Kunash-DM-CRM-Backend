package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.AddonResponse;
import com.DM.CRM.dto.responseDto.PlanPriceResponse;
import com.DM.CRM.dto.responseDto.PlanResponse;
import com.DM.CRM.entity.Addon;
import com.DM.CRM.entity.Plan;
import com.DM.CRM.entity.PlanPrice;
import com.DM.CRM.repository.ClientPlanRepository;
import com.DM.CRM.util.DateTimeUtil;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Entity to response, written by hand, for plans, plan prices and add-ons.
 * Features are stored as one text with a line per feature.
 */
@Component
public class PlanMapper {

    private final PlanPriceResolver priceResolver;
    private final ClientPlanRepository clientPlanRepository;

    public PlanMapper(PlanPriceResolver priceResolver, ClientPlanRepository clientPlanRepository) {
        this.priceResolver = priceResolver;
        this.clientPlanRepository = clientPlanRepository;
    }

    public PlanResponse toResponse(Plan plan) {
        return toResponses(List.of(plan)).get(0);
    }

    public List<PlanResponse> toResponses(List<Plan> plans) {
        LocalDate today = DateTimeUtil.today();
        Map<Long, Long> clientCounts = new HashMap<>();
        for (Object[] row : clientPlanRepository.countCurrentPerPlan(today)) {
            clientCounts.put(((Number) row[0]).longValue(), ((Number) row[1]).longValue());
        }
        List<PlanResponse> result = new ArrayList<>();
        for (Plan plan : plans) {
            PlanPrice current = priceResolver.priceAt(plan.getId(), today);
            PlanPriceResponse upcoming = priceResolver.upcomingAfter(plan.getId(), today)
                    .map(this::toPriceResponse).orElse(null);
            result.add(new PlanResponse(
                    plan.getId(),
                    plan.getName(),
                    plan.getDescription(),
                    splitFeatures(plan.getFeatures()),
                    plan.isActive(),
                    plan.getSortOrder(),
                    current.getMonthlyPrice(),
                    current.getSetupFee(),
                    current.getGstPercent(),
                    current.getEffectiveFrom(),
                    upcoming,
                    clientCounts.getOrDefault(plan.getId(), 0L),
                    plan.getCreatedAt(),
                    plan.getUpdatedAt()));
        }
        return result;
    }

    public PlanPriceResponse toPriceResponse(PlanPrice price) {
        return new PlanPriceResponse(price.getMonthlyPrice(), price.getSetupFee(), price.getGstPercent(),
                price.getEffectiveFrom());
    }

    public AddonResponse toAddonResponse(Addon addon) {
        return new AddonResponse(
                addon.getId(),
                addon.getName(),
                addon.getDescription(),
                addon.getPrice(),
                addon.getBillingType(),
                addon.getBillingType().getLabel(),
                addon.getGstPercent(),
                addon.isActive());
    }

    public List<AddonResponse> toAddonResponses(List<Addon> addons) {
        List<AddonResponse> result = new ArrayList<>();
        for (Addon addon : addons) {
            result.add(toAddonResponse(addon));
        }
        return result;
    }

    /** One feature per line. Empty lines are dropped. Null when there are no features. */
    public static String joinFeatures(List<String> features) {
        if (features == null) {
            return null;
        }
        List<String> clean = new ArrayList<>();
        for (String feature : features) {
            if (feature != null && !feature.isBlank()) {
                clean.add(feature.trim());
            }
        }
        return clean.isEmpty() ? null : String.join("\n", clean);
    }

    private static List<String> splitFeatures(String text) {
        List<String> result = new ArrayList<>();
        if (text != null) {
            for (String line : text.split("\\n")) {
                if (!line.isBlank()) {
                    result.add(line.trim());
                }
            }
        }
        return result;
    }
}
