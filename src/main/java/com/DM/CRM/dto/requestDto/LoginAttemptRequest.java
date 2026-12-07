package com.DM.CRM.dto.requestDto;

/** Internal input for LoginAttemptService.record(). Not exposed as an API body. */
public record LoginAttemptRequest(
        String email,
        Long userId,
        boolean success,
        String failureReason,
        String ipAddress,
        String userAgent) {
}
