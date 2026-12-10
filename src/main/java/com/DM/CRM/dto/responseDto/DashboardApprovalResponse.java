package com.DM.CRM.dto.responseDto;

import java.time.Instant;

/** One item of the approval queue on the Dashboard. type is CREATIVE or CAMPAIGN. */
public record DashboardApprovalResponse(
        String type,
        Long id,
        Long clientId,
        String clientName,
        String title,
        Instant submittedAt,
        long daysWaiting) {
}
