package com.DM.CRM.dto.responseDto;

import java.time.Instant;

public record MetaFormLinkResponse(
        Long id,
        Long clientId,
        Long connectionId,
        String pageName,
        String formId,
        String formName,
        Long campaignId,
        Long ownerUserId,
        String ownerName,
        boolean active,
        int leadsCount,
        Instant lastLeadAt) {
}
