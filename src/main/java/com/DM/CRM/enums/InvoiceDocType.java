package com.DM.CRM.enums;

/**
 * Which kind of billing document a row of the invoices table is.
 */
public enum InvoiceDocType {

    INVOICE("Tax invoice"),
    PROFORMA("Proforma invoice");

    private final String label;

    InvoiceDocType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static InvoiceDocType fromLabel(String label) {
        for (InvoiceDocType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown InvoiceDocType: " + label);
    }
}