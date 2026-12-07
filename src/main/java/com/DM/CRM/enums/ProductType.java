package com.DM.CRM.enums;

/**
 * Kind of item a client sells.
 */
public enum ProductType {

    PRODUCT("Product"),
    PACKAGE("Package"),
    SERVICE("Service");

    private final String label;

    ProductType(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public static ProductType fromLabel(String label) {
        for (ProductType value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ProductType: " + label);
    }
}
