package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One day of a report. Reach is correct for a single day, so it is shown here. */
public record ReportDayRowResponse(
        LocalDate date,
        BigDecimal spend,
        long impressions,
        long reach,
        long clicks,
        long leads,
        long conversions,
        BigDecimal ctr,
        BigDecimal costPerLead) {
}
