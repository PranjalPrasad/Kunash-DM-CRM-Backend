package com.DM.CRM.enums;

/**
 * How an add-on is charged. MONTHLY add-ons belong to a client's plan and appear on every monthly invoice.
 * ONE_TIME add-ons are put on a single invoice by hand.
 */
public enum AddonBillingType {

    MONTHLY("Monthly"),
    ONE_TIME("One time");

    private final String label;

    AddonBillingType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static AddonBillingType fromLabel(String label) {
        for (AddonBillingType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown AddonBillingType: " + label);
    }
}
