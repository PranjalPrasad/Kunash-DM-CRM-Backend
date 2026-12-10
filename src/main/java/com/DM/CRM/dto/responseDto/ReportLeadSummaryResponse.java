package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Leads received in the report period (test leads left out). open, won and lost follow the stage the lead is in today. */
public record ReportLeadSummaryResponse(
        long received,
        long open,
        long won,
        long lost,
        List<ReportCountResponse> bySource) {
}
