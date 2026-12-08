package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Body of PATCH /tasks/{id}/status (drag a card to another column).
 */
public record TaskStatusRequest(@NotNull TaskStatus status) {
}