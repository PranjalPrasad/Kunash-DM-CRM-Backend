package com.DM.CRM.dto.responseDto;

import java.util.List;

/**
 * Task plus its comments and activity (newest first), for the detail panel.
 */
public record TaskDetailResponse(
        TaskResponse task,
        List<TaskLogResponse> logs) {
}