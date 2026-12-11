package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Map;

/**
 * Body of PUT /settings/{section}: only the keys that changed, as text (numbers and true/false are sent as text too).
 * An empty text clears an optional setting, so its default is used again.
 */
public record SettingsUpdateRequest(@NotEmpty @Size(max = 30) Map<String, String> values) {
}
