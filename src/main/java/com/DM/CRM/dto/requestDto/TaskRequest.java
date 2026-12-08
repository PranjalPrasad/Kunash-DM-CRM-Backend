package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Body of POST /tasks (the "New task" form). status left out means TO_DO.
 * relatedType and relatedId go together (both or none).
 */
public record TaskRequest(
        @NotNull Long clientId,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 1000) String description,
        @NotNull Long assigneeUserId,
        @NotNull TaskPriority priority,
        @NotNull LocalDate dueDate,
        TaskStatus status,
        TaskRelatedType relatedType,
        Long relatedId) {
}