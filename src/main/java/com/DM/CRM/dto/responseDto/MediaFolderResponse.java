package com.DM.CRM.dto.responseDto;

import java.time.Instant;

public record MediaFolderResponse(
        Long id,
        Long clientId,
        String name,
        long fileCount,
        Instant createdAt) {
}