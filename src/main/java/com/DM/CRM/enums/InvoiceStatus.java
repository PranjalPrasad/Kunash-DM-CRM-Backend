package com.DM.CRM.enums;

/**
 * Invoice and proforma status.
 */
public enum InvoiceStatus {

    DRAFT("Draft"),
    PROFORMA("Proforma"),
    CONVERTED("Converted"),
    SENT("Sent"),
    PARTIALLY_PAID("Partially paid"),
    PAID("Paid"),
    OVERDUE("Overdue"),
    CANCELLED("Cancelled");

    private final String label;

    InvoiceStatus(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static InvoiceStatus fromLabel(String label) {
        for (InvoiceStatus value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown InvoiceStatus: " + label);
    }
}
