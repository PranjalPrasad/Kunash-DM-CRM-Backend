package com.DM.CRM.enums;

/**
 * The tabs of the Settings screen that are stored as key/value rows. Notifications have their own table (notification_prefs).
 * fromLabel accepts the path word used in the URL (profile, branding, invoicing, whatsapp, security).
 */
public enum SettingSection {

    PROFILE("Profile"),
    BRANDING("Branding"),
    INVOICING("Invoicing and GST"),
    WHATSAPP("WhatsApp"),
    SECURITY("Security");

    private final String label;

    SettingSection(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static SettingSection fromLabel(String label) {
        for (SettingSection value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown SettingSection: " + label);
    }
}
