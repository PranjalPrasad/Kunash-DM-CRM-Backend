package com.DM.CRM.security;


import com.DM.CRM.enums.Role;

/**
 * The signed-in user as seen by Spring Security (the Authentication principal).
 * Built by JwtAuthFilter from the database, so role changes and disabled users take effect at once.
 */
public class AuthUser {

    private final Long userId;
    private final String email;
    private final Role role;
    private final Long clientId;

    public AuthUser(Long userId, String email, Role role, Long clientId) {
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.clientId = clientId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    /** Only set for CLIENT_ADMIN and CLIENT_VIEWER. */
    public Long getClientId() {
        return clientId;
    }
}
