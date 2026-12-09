package com.DM.CRM.enums;

/**
 * State of an A/B experiment on a campaign.
 */
public enum ExperimentStatus {

    RUNNING("Running"),
    COMPLETED("Completed");

    private final String label;

    ExperimentStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ExperimentStatus fromLabel(String label) {
        for (ExperimentStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ExperimentStatus: " + label);
    }
}
