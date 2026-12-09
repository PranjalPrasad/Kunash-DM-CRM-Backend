package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/**
 * Totals and ratios over a period. ctr and conversionRate are percentages.
 * Reach is not added up here, because the same person can be reached on several days.
 */
public record MetricsSummaryResponse(
        BigDecimal spend,
        long impressions,
        long clicks,
        long leads,
        long conversions,
        BigDecimal ctr,
        BigDecimal cpc,
        BigDecimal costPerLead,
        BigDecimal conversionRate) {
}
