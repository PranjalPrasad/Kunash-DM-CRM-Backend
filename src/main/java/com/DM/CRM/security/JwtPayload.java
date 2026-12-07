package com.DM.CRM.security;


import com.DM.CRM.enums.Role;

/**
 * What JwtService reads out of a valid token. role and clientId are null for the short MFA token.
 */
public record JwtPayload(Long userId, Role role, Long clientId, String tokenType) {
}
