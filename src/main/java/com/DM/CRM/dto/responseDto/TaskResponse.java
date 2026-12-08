package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskSource;
import com.DM.CRM.enums.TaskStatus;

import java.time.Instant;
import java.time.LocalDate;

/**
 * overdue and dueToday are worked out on the server with the real date (Asia/Kolkata), and are false for Done tasks.
 * assigneeName is "Unassigned" when nobody could be found.
 * relatedLabel is for example "Creative: Offer banner".
 */
public record TaskResponse(
        Long id,
        Long clientId,
        String clientName,
        String title,
        String description,
        Long assigneeUserId,
        String assigneeName,
        TaskPriority priority,
        String priorityLabel,
        LocalDate dueDate,
        boolean overdue,
        boolean dueToday,
        TaskStatus status,
        String statusLabel,
        TaskSource source,
        String sourceLabel,
        TaskRelatedType relatedType,
        Long relatedId,
        String relatedLabel,
        Instant completedAt,
        Instant createdAt,
        Instant updatedAt) {
}