package com.DM.CRM.provider.dto;

import java.time.Instant;

public record GoogleTokenResult(String accessToken, String refreshToken, Instant expiresAt, String userName) {
}
