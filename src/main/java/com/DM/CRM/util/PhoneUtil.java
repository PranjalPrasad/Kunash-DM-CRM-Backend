package com.DM.CRM.util;

/**
 * Phone helpers for Indian numbers. Leads arrive as "+91 98765 43210", "098765-43210" or "9876543210".
 * normalize keeps the 10 digit mobile when it can find one, otherwise just the digits (max 15).
 */
public final class PhoneUtil {

    private PhoneUtil() {
    }

    /** Null or blank gives null. */
    public static String normalize(String raw) {
        if (raw == null) {
            return null;
        }
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char ch = raw.charAt(i);
            if (ch >= '0' && ch <= '9') {
                digits.append(ch);
            }
        }
        String value = digits.toString();
        if (value.isEmpty()) {
            return null;
        }
        if (value.length() == 12 && value.startsWith("91")) {
            value = value.substring(2);
        } else if (value.length() == 11 && value.startsWith("0")) {
            value = value.substring(1);
        }
        return value.length() > 15 ? value.substring(0, 15) : value;
    }

    /** A valid Indian mobile: 10 digits starting with 6, 7, 8 or 9. */
    public static boolean isValidMobile(String normalized) {
        return normalized != null && normalized.length() == 10 && "6789".indexOf(normalized.charAt(0)) >= 0;
    }
}
