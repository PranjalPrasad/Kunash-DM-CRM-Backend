package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.IntegrationStatus;
import com.DM.CRM.enums.Platform;

import java.time.Instant;

public record AdAccountResponse(
        Long id,
        Long clientId,
        Platform platform,
        String platformLabel,
        String externalId,
        String name,
        String currency,
        IntegrationStatus status,
        String statusLabel,
        Instant lastSyncAt) {
}
