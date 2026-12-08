package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * What a notification says. Used by other modules (listeners, schedulers) when they call
 * NotificationService.notifyUser / notifyClient / notifyAgencyTeam. Not a public API body.
 * linkUrl must be a page inside the CRM, for example "creatives.html?id=12".
 */
public record NotificationRequest(
        @NotNull NotificationType type,
        @NotBlank @Size(max = 150) String title,
        @Size(max = 500) String message,
        Long targetId,
        @Size(max = 255) String linkUrl) {
}