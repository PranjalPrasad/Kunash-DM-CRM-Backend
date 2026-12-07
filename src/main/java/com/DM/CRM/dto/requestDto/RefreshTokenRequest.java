package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;

/** Used by /auth/refresh and /auth/logout. */
public record RefreshTokenRequest(@NotBlank String refreshToken) {
}
