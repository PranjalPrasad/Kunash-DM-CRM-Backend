package com.DM.CRM.enums;

/**
 * Where a notification can be delivered. The channel table in Settings switches these on or off for each event.
 */
public enum NotificationChannel {

    IN_APP("In-app"),
    EMAIL("Email"),
    WHATSAPP("WhatsApp");

    private final String label;

    NotificationChannel(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static NotificationChannel fromLabel(String label) {
        for (NotificationChannel value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown NotificationChannel: " + label);
    }
}
