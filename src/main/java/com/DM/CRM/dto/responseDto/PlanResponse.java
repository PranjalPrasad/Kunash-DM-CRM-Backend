package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * A plan with its price today (monthlyPrice, setupFee, gstPercent) and the next scheduled change, if any.
 * clientCount = clients that are on this plan today.
 */
public record PlanResponse(
        Long id,
        String name,
        String description,
        List<String> features,
        boolean active,
        int sortOrder,
        BigDecimal monthlyPrice,
        BigDecimal setupFee,
        BigDecimal gstPercent,
        LocalDate priceEffectiveFrom,
        PlanPriceResponse upcomingPrice,
        long clientCount,
        Instant createdAt,
        Instant updatedAt) {
}
