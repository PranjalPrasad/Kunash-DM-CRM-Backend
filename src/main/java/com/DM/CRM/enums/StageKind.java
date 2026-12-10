package com.DM.CRM.enums;

/**
 * What a pipeline stage means. New leads land in the first active OPEN stage.
 */
public enum StageKind {

    OPEN("Open"),
    WON("Won"),
    LOST("Lost");

    private final String label;

    StageKind(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static StageKind fromLabel(String label) {
        for (StageKind value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown StageKind: " + label);
    }
}
