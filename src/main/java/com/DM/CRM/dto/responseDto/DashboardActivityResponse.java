package com.DM.CRM.dto.responseDto;

import java.time.Instant;

/** One line of "Recent activity" on the Dashboard (taken from the audit log). */
public record DashboardActivityResponse(
        Long id,
        String categoryLabel,
        Long clientId,
        String clientName,
        String actorName,
        String text,
        Instant createdAt) {
}
