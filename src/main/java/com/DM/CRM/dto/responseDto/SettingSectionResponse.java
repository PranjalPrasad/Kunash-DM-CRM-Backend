package com.DM.CRM.dto.responseDto;

import java.util.Map;

/** One settings tab with its effective values (the saved value, or the default when nothing was saved). All values are text. */
public record SettingSectionResponse(String section, String label, Map<String, String> values) {
}
