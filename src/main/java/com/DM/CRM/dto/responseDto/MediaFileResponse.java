package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.MediaType;

import java.time.Instant;
import java.util.List;

/**
 * downloadUrl and thumbnailUrl are API paths. They need the Authorization header, so the browser
 * must fetch them with the token (see js/api.js) and not use them directly in an img or video tag.
 * thumbnailUrl is null when the file has no thumbnail (videos, documents, webp, svg).
 */
public record MediaFileResponse(
        Long id,
        Long clientId,
        Long folderId,
        String folderName,
        String name,
        MediaType mediaType,
        String typeLabel,
        String contentType,
        long sizeBytes,
        Integer width,
        Integer height,
        String meta,
        List<String> tags,
        String downloadUrl,
        String thumbnailUrl,
        Long uploadedById,
        String uploadedByName,
        Instant createdAt,
        Instant updatedAt) {
}
