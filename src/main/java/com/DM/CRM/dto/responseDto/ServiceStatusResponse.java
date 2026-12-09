package com.DM.CRM.dto.responseDto;

/** One row of the "Services" list on the Integrations screen. mode is the value of app.provider.xxx. */
public record ServiceStatusResponse(String key, String name, String mode, boolean live) {
}
