package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One day of one campaign. source is MANUAL or SYNC. */
public record CampaignMetricResponse(
        LocalDate date,
        BigDecimal spend,
        long impressions,
        long reach,
        long clicks,
        long leads,
        long conversions,
        BigDecimal ctr,
        BigDecimal costPerLead,
        String source) {
}
