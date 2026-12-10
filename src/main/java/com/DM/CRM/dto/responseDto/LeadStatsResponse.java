package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Cards on top of the Leads screen. Test leads are not counted. */
public record LeadStatsResponse(
        long total,
        long open,
        long won,
        long lost,
        long followUpsToday,
        long followUpsOverdue,
        List<LeadStageCountResponse> stages) {
}
