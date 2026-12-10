package com.DM.CRM.util;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Reads the answers of a lead form (Meta webhook) or one row of a lead CSV. Both use almost the same names:
 * full_name, phone_number, email, city. Keys are made lowercase with underscores first, so "Full Name" works too.
 */
public final class LeadFields {

    private static final List<String> NAME_KEYS = List.of("full_name", "name", "fullname", "customer_name", "lead_name");
    private static final List<String> PHONE_KEYS = List.of("phone_number", "phone", "mobile", "mobile_number",
            "contact_number", "whatsapp_number", "phone_no");
    private static final List<String> EMAIL_KEYS = List.of("email", "email_address", "e_mail");
    private static final List<String> CITY_KEYS = List.of("city", "town", "location");

    /** Columns that are understood, or are Meta bookkeeping. They are not copied into the lead notes. */
    private static final Set<String> KNOWN = Set.of("full_name", "name", "fullname", "customer_name", "lead_name",
            "first_name", "last_name", "phone_number", "phone", "mobile", "mobile_number", "contact_number",
            "whatsapp_number", "phone_no", "email", "email_address", "e_mail", "city", "town", "location",
            "id", "created_time", "ad_id", "ad_name", "adset_id", "adset_name", "campaign_id", "campaign_name",
            "form_id", "form_name", "is_organic", "platform", "lead_status");

    private LeadFields() {
    }

    /** "Full Name" and "full-name" both become "full_name". Empty values are dropped. */
    public static Map<String, String> normalizeKeys(Map<String, String> raw) {
        Map<String, String> result = new LinkedHashMap<>();
        if (raw == null) {
            return result;
        }
        for (Map.Entry<String, String> entry : raw.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null || entry.getValue().isBlank()) {
                continue;
            }
            result.put(normalizeKey(entry.getKey()), entry.getValue().trim());
        }
        return result;
    }

    public static String normalizeKey(String key) {
        return key.trim().toLowerCase(Locale.ROOT).replaceAll("[\\s\\-]+", "_").replace("\uFEFF", "");
    }

    /** Full name, or first plus last name. Null when there is none. */
    public static String name(Map<String, String> fields) {
        String name = first(fields, NAME_KEYS);
        if (name != null) {
            return name;
        }
        String first = fields.get("first_name");
        String last = fields.get("last_name");
        String joined = ((first == null ? "" : first) + " " + (last == null ? "" : last)).trim();
        return joined.isEmpty() ? null : joined;
    }

    public static String phone(Map<String, String> fields) {
        return first(fields, PHONE_KEYS);
    }

    public static String email(Map<String, String> fields) {
        return first(fields, EMAIL_KEYS);
    }

    public static String city(Map<String, String> fields) {
        return first(fields, CITY_KEYS);
    }

    /** Extra form questions (not understood above) as "question: answer; question: answer". Null when none. */
    public static String extras(Map<String, String> fields) {
        Map<String, String> left = new HashMap<>(fields);
        left.keySet().removeAll(KNOWN);
        if (left.isEmpty()) {
            return null;
        }
        StringBuilder text = new StringBuilder();
        for (Map.Entry<String, String> entry : new LinkedHashMap<>(fields).entrySet()) {
            if (left.containsKey(entry.getKey())) {
                if (text.length() > 0) {
                    text.append("; ");
                }
                text.append(entry.getKey().replace('_', ' ')).append(": ").append(entry.getValue());
            }
        }
        return text.toString();
    }

    private static String first(Map<String, String> fields, List<String> keys) {
        for (String key : keys) {
            String value = fields.get(key);
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }
}
