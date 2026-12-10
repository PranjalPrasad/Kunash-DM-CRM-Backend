package com.DM.CRM.enums;

/**
 * Kind of lead activity. SYSTEM lines are written by the app (stage or owner changes).
 */
public enum ActivityType {

    CALL("Call"),
    WHATSAPP("WhatsApp"),
    EMAIL("Email"),
    MEETING("Meeting"),
    NOTE("Note"),
    SYSTEM("System");

    private final String label;

    ActivityType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ActivityType fromLabel(String label) {
        for (ActivityType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ActivityType: " + label);
    }
}
