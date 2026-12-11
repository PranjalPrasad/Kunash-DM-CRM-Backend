package com.DM.CRM.dto.responseDto;

/** Branding that every signed-in user may see (top bar, login screen). Nothing private is in here. */
public record PublicSettingsResponse(
        String displayName,
        String tagline,
        String primaryColor,
        String logoUrl,
        boolean whitelabel) {
}
