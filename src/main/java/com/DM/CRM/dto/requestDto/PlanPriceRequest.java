package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A new price of a plan. effectiveFrom must be a future date (after today), so a price change never reaches
 * back to invoices that already exist. A second scheduled change replaces the first one.
 */
public record PlanPriceRequest(
        @NotNull @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal monthlyPrice,
        @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal setupFee,
        @NotNull @DecimalMin("0.00") @DecimalMax("28.00") @Digits(integer = 3, fraction = 2) BigDecimal gstPercent,
        @NotNull LocalDate effectiveFrom) {
}
