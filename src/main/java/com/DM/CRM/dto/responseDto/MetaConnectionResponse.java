package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.IntegrationStatus;

import java.time.Instant;

public record MetaConnectionResponse(
        Long id,
        Long clientId,
        String pageId,
        String pageName,
        Long adAccountId,
        String adAccountName,
        String adAccountExternalId,
        IntegrationStatus status,
        String statusLabel,
        Instant tokenExpiresAt,
        int formLinkCount,
        Instant connectedAt) {
}
