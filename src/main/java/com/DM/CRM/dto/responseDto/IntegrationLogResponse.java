package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.IntegrationLogStatus;
import com.DM.CRM.enums.Platform;

import java.time.Instant;

public record IntegrationLogResponse(
        Long id,
        Long clientId,
        Platform platform,
        String event,
        IntegrationLogStatus status,
        String statusLabel,
        String message,
        Instant createdAt) {
}
