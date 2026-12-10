package com.DM.CRM.enums;

/**
 * Category shown in the audit log filter.
 */
public enum AuditCategory {

    PRICE_CHANGE("Price change"),
    APPROVAL("Approval"),
    CAMPAIGN_EDIT("Campaign edit"),
    USER_ACCESS("User access"),
    BILLING("Billing"),
    SECURITY("Security"),
    DATA_EXPORT("Data export"),
    SETTINGS("Settings"),
    CLIENT("Client"),
    LEAD("Lead");

    private final String label;

    AuditCategory(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static AuditCategory fromLabel(String label) {
        for (AuditCategory value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown AuditCategory: " + label);
    }
}