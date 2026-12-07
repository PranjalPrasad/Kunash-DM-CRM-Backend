package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Create or update a user. password is only used on create (required there, checked against the password policy).
 * clientId is required for CLIENT_ADMIN and CLIENT_VIEWER, ignored for agency roles.
 */
public record UserRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Email @Size(max = 190) String email,
        @Size(max = 20) String phone,
        @NotNull Role role,
        Long clientId,
        @Size(max = 100) String password) {
}
