package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/** One variant with its results and ratios. winner is true for the variant chosen as winner. */
public record ExperimentVariantResponse(
        Long id,
        String label,
        Long creativeId,
        String creativeTitle,
        BigDecimal spend,
        long impressions,
        long clicks,
        long leads,
        long conversions,
        BigDecimal ctr,
        BigDecimal cpc,
        BigDecimal costPerLead,
        BigDecimal conversionRate,
        boolean winner) {
}
