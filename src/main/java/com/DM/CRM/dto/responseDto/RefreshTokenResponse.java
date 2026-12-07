package com.DM.CRM.dto.responseDto;

/** New token pair. The old refresh token stops working (rotation). */
public record RefreshTokenResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresInSeconds) {
}
