package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Create or update a client. Status is changed with PATCH /clients/{id}/status, not here.
 * gstin: 15 characters like 27ABCDE1234F1Z5 (optional).
 */
public record ClientRequest(
        @NotBlank @Size(max = 150) String name,
        @Size(max = 80) String industry,
        @Size(max = 120) String contactName,
        @Pattern(regexp = "^$|^[0-9+\\- ]{7,20}$", message = "Phone must have 7 to 20 digits") String phone,
        @Email @Size(max = 190) String email,
        @Size(max = 190) String website,
        @Pattern(regexp = "^$|^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$", message = "GSTIN format is not valid") String gstin,
        @Size(max = 255) String address,
        @Size(max = 80) String city,
        @Size(max = 80) String state,
        @Size(max = 255) String serviceScope,
        @Size(max = 60) String paymentMethod,
        Long managerUserId,
        LocalDate clientSince) {
}
