package com.DM.CRM.dto.responseDto;

import java.time.Instant;

public record LoginAttemptResponse(
        Long id,
        String email,
        Long userId,
        boolean success,
        String failureReason,
        String ipAddress,
        String userAgent,
        Instant attemptedAt) {
}
