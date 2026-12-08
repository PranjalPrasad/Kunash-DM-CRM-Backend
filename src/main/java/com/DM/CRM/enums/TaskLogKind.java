package com.DM.CRM.enums;

/**
 * Kind of line in the Comments and activity list of a task.
 */
public enum TaskLogKind {

    COMMENT("Comment"),
    ACTIVITY("Activity"),
    SYSTEM("System");

    private final String label;

    TaskLogKind(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static TaskLogKind fromLabel(String label) {
        for (TaskLogKind value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown TaskLogKind: " + label);
    }
}