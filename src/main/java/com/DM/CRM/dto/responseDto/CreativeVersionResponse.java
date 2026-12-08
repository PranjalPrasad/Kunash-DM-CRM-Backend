package com.DM.CRM.dto.responseDto;

import java.time.Instant;
import java.util.List;

public record CreativeVersionResponse(
        Long id,
        int versionNo,
        String note,
        String offer,
        String caption,
        String linkUrl,
        List<CreativeMediaResponse> media,
        Long createdBy,
        String createdByName,
        Instant createdAt) {
}