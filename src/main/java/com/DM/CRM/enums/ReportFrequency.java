package com.DM.CRM.enums;

/**
 * How often a saved report is emailed.
 */
public enum ReportFrequency {

    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly");

    private final String label;

    ReportFrequency(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ReportFrequency fromLabel(String label) {
        for (ReportFrequency value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ReportFrequency: " + label);
    }
}
