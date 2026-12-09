package com.DM.CRM.dto.responseDto;

import java.time.Instant;

/** A saved lesson. createdByName is "System" for lessons saved automatically. */
public record LearningResponse(
        Long id,
        Long clientId,
        Long campaignId,
        String campaignName,
        Long experimentId,
        String text,
        String createdByName,
        Instant createdAt) {
}
