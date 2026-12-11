package com.DM.CRM.service;

import com.DM.CRM.enums.SettingSection;

import java.util.Map;

/**
 * How the rest of the app reads settings. No sign-in or role check, so invoices, jobs and senders can use it.
 * The value is the saved one, or the default from application properties when nothing was saved.
 * Missing text gives "" (never null).
 */
public interface SettingsReader {

    /** Every key of the section with its effective value, in the order of the Settings screen. */
    Map<String, String> section(SettingSection section);

    String get(SettingSection section, String key);

    int getInt(SettingSection section, String key);

    boolean getBoolean(SettingSection section, String key);
}
