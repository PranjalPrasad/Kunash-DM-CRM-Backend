package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/**
 * One line of a report table: a client, a campaign or a platform. id is empty for a platform.
 * ctr and conversionRate are percentages. Reach is not added up here, because the same person can be reached on several days.
 */
public record ReportRowResponse(
        Long id,
        String name,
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
