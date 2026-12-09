package com.DM.CRM.provider.dto;

import java.time.Instant;

/** Result of exchanging the OAuth code with Meta. */
public record MetaTokenResult(String accessToken, Instant expiresAt, String userName, String scopes) {
}