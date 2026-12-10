package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.LeadSource;
import com.DM.CRM.enums.StageKind;

import java.time.Instant;
import java.time.LocalDate;

/**
 * One lead. attempts = unanswered attempts in a row. followUpOverdue is true when nextFollowUpDate is before today
 * and the lead is still open. test = made by the "send test lead" button.
 */
public record LeadResponse(
        Long id,
        Long clientId,
        String clientName,
        Long campaignId,
        String campaignName,
        String name,
        String phone,
        String email,
        String city,
        LeadSource source,
        String sourceLabel,
        Long stageId,
        String stageName,
        StageKind stageKind,
        Long ownerUserId,
        String ownerName,
        int score,
        int attempts,
        int contactCount,
        boolean interested,
        LocalDate nextFollowUpDate,
        boolean followUpOverdue,
        Instant lastActivityAt,
        Instant receivedAt,
        boolean test,
        String notes,
        String lostReason,
        Instant createdAt,
        Instant updatedAt) {
}
