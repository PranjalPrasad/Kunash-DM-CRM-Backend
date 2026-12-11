package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.NotificationType;
import jakarta.validation.constraints.NotNull;

/** One line of the channel table: which channels are on for one event. At least one channel must stay on. */
public record NotificationPrefRequest(
        @NotNull NotificationType type,
        boolean inApp,
        boolean email,
        boolean whatsapp) {
}
