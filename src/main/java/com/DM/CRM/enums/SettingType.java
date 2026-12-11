package com.DM.CRM.enums;

/**
 * How a setting value is checked. All values are stored as text.
 */
public enum SettingType {

    TEXT("Text"),
    INTEGER("Whole number"),
    BOOLEAN("Yes or no");

    private final String label;

    SettingType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static SettingType fromLabel(String label) {
        for (SettingType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown SettingType: " + label);
    }
}
