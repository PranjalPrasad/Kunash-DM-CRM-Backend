package com.DM.CRM.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Settings under app.google (GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET, GOOGLE_DEV_TOKEN, GOOGLE_MCC_ID).
 * Only used when app.provider.google=live.
 */
@ConfigurationProperties(prefix = "app.google")
public record GoogleProperties(
        String clientId,
        String clientSecret,
        String developerToken,
        String managerAccountId,
        String redirectUrl,
        String frontendReturnUrl) {
}
