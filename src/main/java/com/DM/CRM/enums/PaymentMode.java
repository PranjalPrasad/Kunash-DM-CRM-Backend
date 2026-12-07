package com.DM.CRM.enums;

/**
 * How a client paid an invoice.
 */
public enum PaymentMode {

    BANK_TRANSFER("Bank transfer"),
    UPI("UPI"),
    CASH("Cash"),
    CHEQUE("Cheque"),
    RAZORPAY("Razorpay"),
    OTHER("Other");

    private final String label;

    PaymentMode(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static PaymentMode fromLabel(String label) {
        for (PaymentMode value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown PaymentMode: " + label);
    }
}
