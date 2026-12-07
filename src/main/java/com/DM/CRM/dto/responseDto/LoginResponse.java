package com.DM.CRM.dto.responseDto;

/**
 * Login answer.
 * mfaRequired = true: only mfaToken is filled. Call POST /api/auth/mfa/verify next.
 * mfaRequired = false: accessToken, refreshToken, expiresInSeconds and user are filled.
 */
public record LoginResponse(
        boolean mfaRequired,
        String mfaToken,
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresInSeconds,
        UserResponse user) {
}
