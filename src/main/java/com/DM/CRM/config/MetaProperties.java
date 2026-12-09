package com.DM.CRM.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Settings under app.meta. Real values come from environment variables only when
 * app.provider.meta=live (META_APP_ID, META_APP_SECRET, META_VERIFY_TOKEN).
 * redirectUrl = the backend callback URL registered in the Meta app.
 * frontendReturnUrl = page the browser is sent to after the callback finishes.
 */
@ConfigurationProperties(prefix = "app.meta")
public record MetaProperties(
        String appId,
        String appSecret,
        String verifyToken,
        String redirectUrl,
        String frontendReturnUrl,
        String graphVersion,
        String scopes) {
}
