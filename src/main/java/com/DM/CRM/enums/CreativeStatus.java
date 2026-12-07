package com.DM.CRM.enums;

/**
 * Creative approval status.
 */
public enum CreativeStatus {

    DRAFT("Draft"),
    WAITING_FOR_APPROVAL("Waiting for approval"),
    APPROVED("Approved"),
    CHANGES_REQUESTED("Changes requested"),
    OUTDATED("Outdated");

    private final String label;

    CreativeStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static CreativeStatus fromLabel(String label) {
        for (CreativeStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown CreativeStatus: " + label);
    }
}