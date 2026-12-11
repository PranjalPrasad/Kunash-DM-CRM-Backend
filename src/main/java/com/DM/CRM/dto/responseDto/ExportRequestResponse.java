package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ExportStatus;

import java.time.Instant;

public record ExportRequestResponse(
        Long id,
        Long clientId,
        String clientName,
        ExportStatus status,
        String statusLabel,
        String fileName,
        Long fileSize,
        Integer rowCount,
        Instant expiresAt,
        String errorMessage,
        Instant createdAt) {
}
