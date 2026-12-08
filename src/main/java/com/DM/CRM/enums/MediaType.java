package com.DM.CRM.enums;

/**
 * Kind of file in the media library. The labels match the tabs on the Media screen.
 */
public enum MediaType {

    IMAGE("Image"),
    VIDEO("Video"),
    DOCUMENT("Document");

    private final String label;

    MediaType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static MediaType fromLabel(String label) {
        for (MediaType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown MediaType: " + label);
    }
}