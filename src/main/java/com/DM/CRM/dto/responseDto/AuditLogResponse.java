package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.AuditCategory;

import java.time.Instant;

public record AuditLogResponse(
        Long id,
        AuditCategory category,
        String categoryLabel,
        Long clientId,
        Long targetId,
        Long actorUserId,
        String actorName,
        String actorRole,
        String text,
        String prevHash,
        String hash,
        Instant createdAt) {
}
