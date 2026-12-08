package com.DM.CRM.dto.responseDto;

import java.time.Instant;

public record CreativeCommentResponse(
        Long id,
        Long creativeId,
        String text,
        Long authorId,
        String authorName,
        String authorRole,
        Instant createdAt) {
}