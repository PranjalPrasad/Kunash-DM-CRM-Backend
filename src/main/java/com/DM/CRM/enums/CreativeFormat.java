package com.DM.CRM.enums;

/**
 * Format of a creative. The labels match the Format filter on the Creatives screen.
 */
public enum CreativeFormat {

    IMAGE("Image"),
    VIDEO("Video"),
    CAROUSEL("Carousel");

    private final String label;

    CreativeFormat(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static CreativeFormat fromLabel(String label) {
        for (CreativeFormat value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown CreativeFormat: " + label);
    }
}