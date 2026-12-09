package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Body of POST /campaigns/{id}/metrics: the numbers of one day (typed in by hand).
 * Sending the same date again replaces that day.
 */
public record CampaignMetricRequest(
        @NotNull LocalDate date,
        @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal spend,
        @Min(0) long impressions,
        @Min(0) long reach,
        @Min(0) long clicks,
        @Min(0) long leads,
        @Min(0) long conversions) {
}
