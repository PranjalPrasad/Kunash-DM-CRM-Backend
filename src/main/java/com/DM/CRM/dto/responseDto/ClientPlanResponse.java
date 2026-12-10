package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * The plan of a client with what it costs every month.
 * basePrice = custom price or plan price. planPrice = basePrice after the discount.
 * monthlySubtotal = planPrice + add-ons, before GST. monthlyGst is the GST of every line added up.
 * monthlyTotal = subtotal + GST. The setup fee is charged once, on the first invoice (0 when waived).
 * Prices are taken as on the quote date (today, or the start date of a plan that starts later).
 */
public record ClientPlanResponse(
        Long id,
        Long clientId,
        Long planId,
        String planName,
        BigDecimal customMonthlyPrice,
        BigDecimal discountPercent,
        boolean waiveSetupFee,
        LocalDate startDate,
        LocalDate endDate,
        String notes,
        LocalDate quoteDate,
        BigDecimal basePrice,
        BigDecimal discountAmount,
        BigDecimal planPrice,
        BigDecimal planGstPercent,
        BigDecimal planGst,
        List<ClientPlanAddonResponse> addons,
        BigDecimal monthlySubtotal,
        BigDecimal monthlyGst,
        BigDecimal monthlyTotal,
        BigDecimal setupFee,
        BigDecimal setupGst,
        BigDecimal setupTotal,
        Instant createdAt) {
}
