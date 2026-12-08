package com.DM.CRM.enums;

/**
 * Priority of a task. Urgent is the first, Low the last.
 */
public enum TaskPriority {

    URGENT("Urgent"),
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low");

    private final String label;

    TaskPriority(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static TaskPriority fromLabel(String label) {
        for (TaskPriority value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown TaskPriority: " + label);
    }
}