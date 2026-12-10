package com.DM.CRM.enums;

/**
 * Where a lead came from.
 */
public enum LeadSource {

    META_FORM("Meta lead form"),
    CSV_IMPORT("CSV import"),
    MANUAL("Manual");

    private final String label;

    LeadSource(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static LeadSource fromLabel(String label) {
        for (LeadSource value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown LeadSource: " + label);
    }
}
