package com.DM.CRM.settings;

import com.DM.CRM.enums.SettingSection;
import com.DM.CRM.enums.SettingType;

/**
 * The rule for one setting: where it lives, its type and what a valid value looks like.
 * TEXT: max is the longest text. INTEGER: min and max are the allowed range. pattern (TEXT only) is a full-match regex
 * and patternHint is the message the user sees when it does not match. sensitive values are hidden in the audit log.
 */
public record SettingDefinition(
        SettingSection section,
        String key,
        SettingType type,
        int min,
        int max,
        String pattern,
        String patternHint,
        boolean required,
        boolean sensitive,
        boolean upperCase) {
}
