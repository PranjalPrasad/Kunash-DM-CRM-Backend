package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.ClientPlanAddonResponse;
import com.DM.CRM.dto.responseDto.ClientPlanResponse;
import com.DM.CRM.entity.Addon;
import com.DM.CRM.entity.ClientPlan;
import com.DM.CRM.entity.ClientPlanAddon;
import com.DM.CRM.entity.Plan;
import com.DM.CRM.entity.PlanPrice;
import com.DM.CRM.exception.NotFoundException;
import com.DM.CRM.repository.AddonRepository;
import com.DM.CRM.repository.ClientPlanAddonRepository;
import com.DM.CRM.repository.PlanRepository;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response for a client plan, including the price calculation.
 * Example: custom price 22000 + 2 x add-on 3500 = subtotal 29000, GST 18% = 5220, monthly total 34220.
 * GST is worked out line by line (plan line, then each add-on line) and the lines are added up.
 * TDS is not part of a plan quote: it belongs to the invoice (Step 15).
 */
@Component
public class ClientPlanMapper {

    private final PlanRepository planRepository;
    private final AddonRepository addonRepository;
    private final ClientPlanAddonRepository clientPlanAddonRepository;
    private final PlanPriceResolver priceResolver;

    public ClientPlanMapper(PlanRepository planRepository,
                            AddonRepository addonRepository,
                            ClientPlanAddonRepository clientPlanAddonRepository,
                            PlanPriceResolver priceResolver) {
        this.planRepository = planRepository;
        this.addonRepository = addonRepository;
        this.clientPlanAddonRepository = clientPlanAddonRepository;
        this.priceResolver = priceResolver;
    }

    /** quoteDate decides which plan price and which add-on prices are used. */
    public ClientPlanResponse toResponse(ClientPlan clientPlan, LocalDate quoteDate) {
        Plan plan = planRepository.findById(clientPlan.getPlanId())
                .orElseThrow(() -> new NotFoundException("Plan not found"));
        PlanPrice price = priceResolver.priceAt(plan.getId(), quoteDate);

        BigDecimal base = clientPlan.getCustomMonthlyPrice() != null
                ? clientPlan.getCustomMonthlyPrice() : price.getMonthlyPrice();
        BigDecimal discountAmount = clientPlan.getDiscountPercent() == null
                ? MoneyUtil.ZERO : MoneyUtil.percentOf(base, clientPlan.getDiscountPercent());
        BigDecimal planNet = MoneyUtil.subtract(base, discountAmount);
        BigDecimal planGst = MoneyUtil.percentOf(planNet, price.getGstPercent());

        List<ClientPlanAddon> links = clientPlanAddonRepository.findByClientPlanId(clientPlan.getId());
        Set<Long> addonIds = new HashSet<>();
        for (ClientPlanAddon link : links) {
            addonIds.add(link.getAddonId());
        }
        Map<Long, Addon> addons = new HashMap<>();
        if (!addonIds.isEmpty()) {
            for (Addon addon : addonRepository.findAllById(addonIds)) {
                addons.put(addon.getId(), addon);
            }
        }
        BigDecimal subtotal = planNet;
        BigDecimal gst = planGst;
        List<ClientPlanAddonResponse> lines = new ArrayList<>();
        for (ClientPlanAddon link : links) {
            Addon addon = addons.get(link.getAddonId());
            if (addon == null) {
                continue;
            }
            BigDecimal lineTotal = MoneyUtil.multiply(addon.getPrice(), BigDecimal.valueOf(link.getQuantity()));
            BigDecimal lineGst = MoneyUtil.percentOf(lineTotal, addon.getGstPercent());
            subtotal = MoneyUtil.add(subtotal, lineTotal);
            gst = MoneyUtil.add(gst, lineGst);
            lines.add(new ClientPlanAddonResponse(addon.getId(), addon.getName(), link.getQuantity(),
                    MoneyUtil.round(addon.getPrice()), addon.getGstPercent(), lineTotal, lineGst));
        }
        BigDecimal setupFee = clientPlan.isWaiveSetupFee() ? MoneyUtil.ZERO : MoneyUtil.round(price.getSetupFee());
        BigDecimal setupGst = MoneyUtil.percentOf(setupFee, price.getGstPercent());

        return new ClientPlanResponse(
                clientPlan.getId(),
                clientPlan.getClientId(),
                plan.getId(),
                plan.getName(),
                clientPlan.getCustomMonthlyPrice(),
                clientPlan.getDiscountPercent(),
                clientPlan.isWaiveSetupFee(),
                clientPlan.getStartDate(),
                clientPlan.getEndDate(),
                clientPlan.getNotes(),
                quoteDate,
                MoneyUtil.round(base),
                discountAmount,
                planNet,
                price.getGstPercent(),
                planGst,
                lines,
                subtotal,
                gst,
                MoneyUtil.add(subtotal, gst),
                setupFee,
                setupGst,
                MoneyUtil.add(setupFee, setupGst),
                clientPlan.getCreatedAt());
    }
}
