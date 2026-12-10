package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ActivityType;

/** Follow-up rule of one activity type. */
public record ActivityRuleResponse(ActivityType activityType, String activityTypeLabel, int followUpDays, int maxAttempts) {
}
