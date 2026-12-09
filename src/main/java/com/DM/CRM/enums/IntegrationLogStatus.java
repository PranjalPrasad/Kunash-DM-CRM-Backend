package com.DM.CRM.enums;

/**
 * Result line of the integration log.
 */
public enum IntegrationLogStatus {

    SUCCESS("Success"),
    WARNING("Warning"),
    ERROR("Error");

    private final String label;

    IntegrationLogStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static IntegrationLogStatus fromLabel(String label) {
        for (IntegrationLogStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown IntegrationLogStatus: " + label);
    }
}

