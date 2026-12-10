package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.ActivityOutcome;
import com.DM.CRM.enums.ActivityType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Body of POST /leads/{id}/activities. type is CALL, WHATSAPP, EMAIL, MEETING or NOTE.
 * outcome is needed for everything except NOTE. nextFollowUpDate is optional: left empty, the follow-up rule
 * of the type sets it (for example tomorrow for a call).
 */
public record LeadActivityRequest(
        @NotNull ActivityType type,
        ActivityOutcome outcome,
        @Size(max = 500) String note,
        LocalDate nextFollowUpDate) {
}
