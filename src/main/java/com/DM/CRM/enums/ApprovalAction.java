package com.DM.CRM.enums;

/**
 * One line in the approval history of a creative.
 */
public enum ApprovalAction {

    SUBMITTED("Submitted for approval"),
    APPROVED("Approved"),
    CHANGES_REQUESTED("Changes requested"),
    MARKED_OUTDATED("Marked outdated");

    private final String label;

    ApprovalAction(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ApprovalAction fromLabel(String label) {
        for (ApprovalAction value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ApprovalAction: " + label);
    }
}