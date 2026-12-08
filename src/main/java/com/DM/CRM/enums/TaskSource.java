package com.DM.CRM.enums;

/**
 * Where a task came from. Price change tasks are created by the system.
 */
public enum TaskSource {

    MANUAL("Manual"),
    PRICE_CHANGE("Price change");

    private final String label;

    TaskSource(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static TaskSource fromLabel(String label) {
        for (TaskSource value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown TaskSource: " + label);
    }
}