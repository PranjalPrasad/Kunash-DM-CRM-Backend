package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Body of PUT /tasks/{id} (the "Edit task" form). The client of a task never changes.
 */
public record TaskUpdateRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 1000) String description,
        @NotNull Long assigneeUserId,
        @NotNull TaskPriority priority,
        @NotNull LocalDate dueDate,
        @NotNull TaskStatus status,
        TaskRelatedType relatedType,
        Long relatedId) {
}