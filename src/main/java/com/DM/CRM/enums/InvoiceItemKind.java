package com.DM.CRM.enums;

/**
 * What an invoice line is for. PLAN, ADDON and SETUP come from the client plan, CUSTOM is typed by hand.
 */
public enum InvoiceItemKind {

    PLAN("Plan"),
    ADDON("Add-on"),
    SETUP("Setup fee"),
    CUSTOM("Custom");

    private final String label;

    InvoiceItemKind(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static InvoiceItemKind fromLabel(String label) {
        for (InvoiceItemKind value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown InvoiceItemKind: " + label);
    }
}