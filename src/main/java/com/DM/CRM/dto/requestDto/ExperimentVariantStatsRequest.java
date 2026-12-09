package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/** Results of one variant. These are totals so far (not daily numbers). */
public record ExperimentVariantStatsRequest(
        @NotNull Long variantId,
        @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal spend,
        @Min(0) long impressions,
        @Min(0) long clicks,
        @Min(0) long leads,
        @Min(0) long conversions) {
}
