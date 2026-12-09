package com.DM.CRM.provider.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One day of numbers of one Meta campaign (from the Insights API). */
public record MetaInsightRow(
        LocalDate date,
        BigDecimal spend,
        long impressions,
        long reach,
        long clicks,
        long leads) {
}
