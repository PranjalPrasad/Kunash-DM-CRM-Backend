package com.DM.CRM.enums;
/**
 * Campaign state machine: Draft > Waiting for approval > Approved > Scheduled > Active > Paused > Completed.
 */
public enum CampaignStatus {

    DRAFT("Draft"),
    WAITING_FOR_APPROVAL("Waiting for approval"),
    APPROVED("Approved"),
    SCHEDULED("Scheduled"),
    ACTIVE("Active"),
    PAUSED("Paused"),
    COMPLETED("Completed");

    private final String label;

    CampaignStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static CampaignStatus fromLabel(String label) {
        for (CampaignStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown CampaignStatus: " + label);
    }
}
