package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.MediaType;

/**
 * A file of a creative. The urls are API paths and need the Authorization header (see MediaFileResponse).
 */
public record CreativeMediaResponse(
        Long id,
        String name,
        MediaType mediaType,
        String thumbnailUrl,
        String downloadUrl) {
}