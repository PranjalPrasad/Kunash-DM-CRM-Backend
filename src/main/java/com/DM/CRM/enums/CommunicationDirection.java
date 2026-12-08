package com.DM.CRM.enums;

/**
 * Who started the interaction. Frontend field: dir = in | out.
 */
public enum CommunicationDirection {

    IN("From client"),
    OUT("From us");

    private final String label;

    CommunicationDirection(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
