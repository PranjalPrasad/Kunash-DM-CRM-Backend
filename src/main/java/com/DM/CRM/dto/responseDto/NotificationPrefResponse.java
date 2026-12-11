package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.NotificationType;

public record NotificationPrefResponse(
        NotificationType type,
        String label,
        boolean inApp,
        boolean email,
        boolean whatsapp) {
}
