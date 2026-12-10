package com.DM.CRM.enums;

/**
 * State of an online payment link (Razorpay). Only one link per invoice is CREATED at a time.
 */
public enum PaymentLinkStatus {

    CREATED("Created"),
    PAID("Paid"),
    CANCELLED("Cancelled");

    private final String label;

    PaymentLinkStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static PaymentLinkStatus fromLabel(String label) {
        for (PaymentLinkStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown PaymentLinkStatus: " + label);
    }
}