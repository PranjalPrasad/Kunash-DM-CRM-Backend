package com.DM.CRM.enums;


/**
 * Task board columns.
 */
public enum TaskStatus {

    TO_DO("To do"),
    IN_PROGRESS("In progress"),
    IN_REVIEW("In review"),
    DONE("Done");

    private final String label;

    TaskStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static TaskStatus fromLabel(String label) {
        for (TaskStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown TaskStatus: " + label);
    }
}
