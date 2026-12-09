package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.IntegrationStatus;

import java.time.Instant;

/** healthy = the link is active AND the connection works. message explains what to fix when false. */
public record MetaFormLinkStatusResponse(
        Long id,
        boolean active,
        boolean healthy,
        IntegrationStatus connectionStatus,
        int leadsCount,
        Instant lastLeadAt,
        String message) {
}
