package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ActivityOutcome;
import com.DM.CRM.enums.ActivityType;

import java.time.Instant;
import java.time.LocalDate;

/** One line of the lead timeline. createdByName is "System" for automatic lines. */
public record LeadActivityResponse(
        Long id,
        ActivityType type,
        String typeLabel,
        ActivityOutcome outcome,
        String outcomeLabel,
        String note,
        LocalDate nextFollowUpDate,
        Long createdBy,
        String createdByName,
        Instant createdAt) {
}
