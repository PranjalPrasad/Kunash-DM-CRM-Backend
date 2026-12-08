package com.DM.CRM.enums;

/**
 * What a task is about (the Related to column on the Tasks screen).
 */
public enum TaskRelatedType {

    CREATIVE("Creative"),
    CAMPAIGN("Campaign"),
    INVOICE("Invoice"),
    LEAD("Lead"),
    MEDIA("Media library");

    private final String label;

    TaskRelatedType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static TaskRelatedType fromLabel(String label) {
        for (TaskRelatedType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown TaskRelatedType: " + label);
    }
}