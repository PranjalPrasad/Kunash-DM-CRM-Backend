package com.DM.CRM.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Settings under app.security in application.yml. Secrets come from environment variables.
 */
@ConfigurationProperties(prefix = "app.security")
public record SecurityProperties(
        String jwtSecret,
        String tokenCryptoKey,
        String issuer,
        String totpIssuer,
        int accessTokenMinutes,
        int mfaTokenMinutes,
        int refreshTokenDays,
        int idleTimeoutMinutes,
        int maxFailedLogins,
        int lockMinutes) {
}
