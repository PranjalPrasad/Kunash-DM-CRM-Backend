package com.DM.CRM.enums;

/**
 * Ad platform of a campaign.
 */
public enum Platform {

    META("Meta"),
    GOOGLE("Google Ads"),
    META_GOOGLE("Meta + Google"),
    LINKEDIN("LinkedIn"),
    WHATSAPP("WhatsApp");

    private final String label;

    Platform(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static Platform fromLabel(String label) {
        for (Platform value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown Platform: " + label);
    }
}
