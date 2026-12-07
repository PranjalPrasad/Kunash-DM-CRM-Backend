package com.DM.CRM.enums;

/**
 * The 7 roles. Client roles are tied to exactly one client (users.client_id).
 * Agency roles see only the clients assigned to them in user_client_access (Owner sees all).
 */
public enum Role {

    OWNER("Agency owner", false),
    MANAGER("Agency manager", false),
    ADS_MANAGER("Ads manager", false),
    DESIGNER("Designer", false),
    ACCOUNTANT("Accountant", false),
    CLIENT_ADMIN("Client admin", true),
    CLIENT_VIEWER("Client viewer", true);

    private final String label;
    private final boolean clientRole;

    Role(String label, boolean clientRole) {
        this.label = label;
        this.clientRole = clientRole;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    /** True for Client admin and Client viewer. */
    public boolean isClientRole() {
        return clientRole;
    }

    /** True for the 5 agency (staff) roles. */
    public boolean isStaff() {
        return !clientRole;
    }

    /** Name used by Spring Security, for example ROLE_OWNER. */
    public String getAuthority() {
        return "ROLE_" + name();
    }

    public static Role fromLabel(String label) {
        for (Role value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown Role: " + label);
    }
}