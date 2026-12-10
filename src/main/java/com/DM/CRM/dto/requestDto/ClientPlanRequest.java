package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Body of PUT /clients/{id}/plan: gives the client a plan from startDate.
 * customMonthlyPrice replaces the plan price for this client. discountPercent is taken off the plan price.
 * Send at most one of the two. addons are the monthly add-ons (full list, replaces the old one).
 * First plan of a client: any start date. Changing a plan later: start today or later, after the current start.
 */
public record ClientPlanRequest(
        @NotNull Long planId,
        @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal customMonthlyPrice,
        @DecimalMin(value = "0.01", message = "must be more than 0") @DecimalMax("100.00") @Digits(integer = 3, fraction = 2) BigDecimal discountPercent,
        boolean waiveSetupFee,
        @NotNull LocalDate startDate,
        @Size(max = 500) String notes,
        @Size(max = 20) @Valid List<ClientPlanAddonRequest> addons) {
}
