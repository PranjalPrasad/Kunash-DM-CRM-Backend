package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.Role;

import java.time.Instant;
import java.util.List;

/**
 * User as the browser sees it. Never contains the password hash.
 * clientIds: client users = their one client; staff = assigned clients; Owner = empty (opens all).
 */
public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        Role role,
        String roleLabel,
        EntityStatus status,
        Long clientId,
        List<Long> clientIds,
        boolean mfaEnabled,
        Instant lastLoginAt,
        Instant createdAt) {
}
