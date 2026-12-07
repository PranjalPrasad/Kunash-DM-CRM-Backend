package com.DM.CRM.enums;

/**
 * Events from the notification settings screen (settings.js).
 */
public enum NotificationType {

    APPROVAL("Creative waiting for approval"),
    RESPONSE("Client approved or asked for changes"),
    OUTDATED("Outdated creative after a price change"),
    LEAD("New lead received"),
    DUE("Invoice due soon"),
    OVERDUE("Invoice overdue"),
    AD_FAIL("Ad account connection failed or expiring"),
    REPORT("Scheduled report ready"),
    TASK("Task assigned"),
    PAYMENT("Payment received"),
    GENERAL("General");

    private final String label;

    NotificationType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static NotificationType fromLabel(String label) {
        for (NotificationType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown NotificationType: " + label);
    }
}
