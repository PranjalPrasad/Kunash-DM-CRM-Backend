package com.DM.CRM.enums;

/**
 * State of an ad-account connection or token (integrations.js).
 */
public enum IntegrationStatus {

    CONNECTED("Connected"),
    EXPIRING("Expiring soon"),
    EXPIRED("Expired"),
    DISCONNECTED("Disconnected"),
    PENDING("Pending approval");

    private final String label;

    IntegrationStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static IntegrationStatus fromLabel(String label) {
        for (IntegrationStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown IntegrationStatus: " + label);
    }
}
