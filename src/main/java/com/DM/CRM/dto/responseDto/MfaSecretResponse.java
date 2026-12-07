package com.DM.CRM.dto.responseDto;

/**
 * MFA setup data. secret, otpAuthUri and qrCodeDataUri are only filled by /auth/mfa/setup (shown once).
 * enabled = true after /auth/mfa/enable succeeds.
 */
public record MfaSecretResponse(
        String secret,
        String otpAuthUri,
        String qrCodeDataUri,
        boolean enabled) {
}
