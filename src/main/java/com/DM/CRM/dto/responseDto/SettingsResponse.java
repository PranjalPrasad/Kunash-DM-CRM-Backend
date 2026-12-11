package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Answer of GET /settings: every section with its effective values. */
public record SettingsResponse(List<SettingSectionResponse> sections) {
}
