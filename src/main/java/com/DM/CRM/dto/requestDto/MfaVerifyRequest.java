package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/** Second login step: the mfaToken from /auth/login plus the 6-digit code from the authenticator app. */
public record MfaVerifyRequest(
        @NotBlank String mfaToken,
        @NotBlank @Pattern(regexp = "\\d{6}", message = "must be 6 digits") String code) {
}
