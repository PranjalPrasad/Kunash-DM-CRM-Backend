package com.DM.CRM.enums;

/**
 * Life of a data export: PENDING while the ZIP is built, READY until it expires, FAILED if it could not be built.
 */
public enum ExportStatus {

    PENDING("Preparing"),
    READY("Ready"),
    FAILED("Failed"),
    EXPIRED("Expired");

    private final String label;

    ExportStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ExportStatus fromLabel(String label) {
        for (ExportStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ExportStatus: " + label);
    }
}
