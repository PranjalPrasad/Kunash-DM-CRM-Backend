package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.ActivityType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** Follow-up rule of one type (CALL, WHATSAPP, EMAIL or MEETING). */
public record ActivityRuleRequest(
        @NotNull ActivityType activityType,
        @Min(0) @Max(60) int followUpDays,
        @Min(1) @Max(20) int maxAttempts) {
}
