package com.DM.CRM.settings;

import com.DM.CRM.enums.SettingSection;
import com.DM.CRM.enums.SettingType;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Every setting the server accepts. A key that is not listed here is refused, so nobody can store random data.
 * No secrets live here: API keys, tokens and passwords stay in environment variables.
 * To add a setting: add one line below, and its default in SettingsReaderImpl.
 */
@Component
public class SettingDefinitions {

    private static final String EMAIL = "^[^@\\s<>]+@[^@\\s<>]+\\.[^@\\s<>]+$";
    private static final String PHONE = "^\\+?[0-9][0-9 \\-]{6,18}$";
    private static final String URL = "^https?://[^\\s<>]+$";

    private final List<SettingDefinition> all = new ArrayList<>();

    public SettingDefinitions() {
        SettingSection p = SettingSection.PROFILE;
        text(p, "agencyName", 120, null, null, true, false, false);
        text(p, "ownerName", 120, null, null, false, false, false);
        text(p, "email", 150, EMAIL, "Enter a valid email address", false, false, false);
        text(p, "phone", 20, PHONE, "Enter a valid phone number", false, false, false);
        text(p, "website", 150, URL, "Website must start with http:// or https://", false, false, false);
        text(p, "city", 80, null, null, false, false, false);
        text(p, "state", 80, null, null, false, false, false);

        SettingSection b = SettingSection.BRANDING;
        text(b, "displayName", 120, null, null, true, false, false);
        text(b, "tagline", 150, null, null, false, false, false);
        text(b, "primaryColor", 7, "^#[0-9A-Fa-f]{6}$", "Colour must look like #1D4ED8", true, false, false);
        text(b, "logoUrl", 255, URL, "Logo address must start with http:// or https://", false, false, false);
        bool(b, "whitelabel");

        SettingSection i = SettingSection.INVOICING;
        text(i, "gstin", 15, "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$", "GSTIN must look like 27ABCDE1234F1Z5", false, false, true);
        text(i, "state", 80, null, null, true, false, false);
        text(i, "address", 255, null, null, false, false, false);
        text(i, "bankName", 100, null, null, false, false, false);
        text(i, "accountName", 120, null, null, false, false, false);
        text(i, "accountNumber", 20, "^[0-9]{6,20}$", "Account number must be 6 to 20 digits", false, true, false);
        text(i, "ifsc", 11, "^[A-Z]{4}0[A-Z0-9]{6}$", "IFSC must look like HDFC0001234", false, false, true);
        text(i, "upiId", 80, "^[A-Za-z0-9._\\-]{2,}@[A-Za-z]{2,}$", "UPI id must look like name@bank", false, false, false);
        text(i, "invoicePrefix", 3, "^[A-Z]{2,3}$", "Invoice prefix must be 2 or 3 capital letters (a GST invoice number can have 16 characters)", true, false, true);
        text(i, "proformaPrefix", 3, "^[A-Z]{2,3}$", "Proforma prefix must be 2 or 3 capital letters", true, false, true);
        integer(i, "dueDays", 1, 90);
        text(i, "sacCode", 8, "^[0-9]{6,8}$", "SAC code must be 6 to 8 digits", true, false, false);
        text(i, "terms", 500, null, null, false, false, false);
        integer(i, "remindBeforeDays", 0, 30);
        integer(i, "overdueEveryDays", 1, 30);

        SettingSection w = SettingSection.WHATSAPP;
        bool(w, "enabled");
        text(w, "businessNumber", 20, PHONE, "Enter a valid WhatsApp business number", false, false, false);
        text(w, "phoneNumberId", 30, "^[0-9]{5,30}$", "Phone number id has digits only", false, false, false);
        text(w, "displayName", 100, null, null, false, false, false);

        SettingSection s = SettingSection.SECURITY;
        integer(s, "maxFailedLogins", 3, 10);
        integer(s, "lockMinutes", 5, 120);
        integer(s, "idleTimeoutMinutes", 5, 480);
        bool(s, "mfaRequiredForStaff");
    }

    public List<SettingDefinition> forSection(SettingSection section) {
        List<SettingDefinition> result = new ArrayList<>();
        for (SettingDefinition definition : all) {
            if (definition.section() == section) {
                result.add(definition);
            }
        }
        return result;
    }

    public Optional<SettingDefinition> find(SettingSection section, String key) {
        for (SettingDefinition definition : all) {
            if (definition.section() == section && definition.key().equals(key)) {
                return Optional.of(definition);
            }
        }
        return Optional.empty();
    }

    private void text(SettingSection section, String key, int max, String pattern, String hint,
                      boolean required, boolean sensitive, boolean upperCase) {
        all.add(new SettingDefinition(section, key, SettingType.TEXT, 0, max, pattern, hint, required, sensitive, upperCase));
    }

    private void integer(SettingSection section, String key, int min, int max) {
        all.add(new SettingDefinition(section, key, SettingType.INTEGER, min, max, null, null, true, false, false));
    }

    private void bool(SettingSection section, String key) {
        all.add(new SettingDefinition(section, key, SettingType.BOOLEAN, 0, 0, null, null, true, false, false));
    }
}
