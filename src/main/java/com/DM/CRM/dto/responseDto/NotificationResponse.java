package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.NotificationType;

import java.time.Instant;

public record NotificationResponse(
        Long id,
        Long clientId,
        NotificationType type,
        String typeLabel,
        String title,
        String message,
        Long targetId,
        String linkUrl,
        boolean read,
        Instant readAt,
        Instant createdAt) {
}