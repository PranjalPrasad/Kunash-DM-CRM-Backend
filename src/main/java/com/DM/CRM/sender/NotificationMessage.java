package com.DM.CRM.sender;

import com.DM.CRM.enums.NotificationType;

/**
 * One message for one receiver, as handed to every channel sender (in-app, email, WhatsApp).
 */
public record NotificationMessage(
        Long userId,
        Long clientId,
        NotificationType type,
        String title,
        String message,
        Long targetId,
        String linkUrl) {
}
