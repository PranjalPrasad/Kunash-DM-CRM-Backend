package com.DM.CRM.security;

import com.DM.CRM.config.SecurityProperties;
import com.DM.CRM.exception.AppException;
import dev.samstevens.totp.code.CodeVerifier;
import dev.samstevens.totp.code.DefaultCodeGenerator;
import dev.samstevens.totp.code.DefaultCodeVerifier;
import dev.samstevens.totp.code.HashingAlgorithm;
import dev.samstevens.totp.exceptions.QrGenerationException;
import dev.samstevens.totp.qr.QrData;
import dev.samstevens.totp.qr.QrGenerator;
import dev.samstevens.totp.qr.ZxingPngQrGenerator;
import dev.samstevens.totp.secret.DefaultSecretGenerator;
import dev.samstevens.totp.secret.SecretGenerator;
import dev.samstevens.totp.time.SystemTimeProvider;
import dev.samstevens.totp.util.Utils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * Two-step login with an authenticator app (Google Authenticator, Authy and so on). No vendor needed.
 */
@Service
public class TotpService {

    private final SecurityProperties properties;
    private final SecretGenerator secretGenerator = new DefaultSecretGenerator();
    private final QrGenerator qrGenerator = new ZxingPngQrGenerator();
    private final CodeVerifier codeVerifier;

    public TotpService(SecurityProperties properties) {
        this.properties = properties;
        DefaultCodeVerifier verifier = new DefaultCodeVerifier(new DefaultCodeGenerator(), new SystemTimeProvider());
        // accept the code one 30-second step before or after, for small clock differences
        verifier.setAllowedTimePeriodDiscrepancy(1);
        this.codeVerifier = verifier;
    }

    public String generateSecret() {
        return secretGenerator.generate();
    }

    /** otpauth:// link that authenticator apps understand. */
    public String otpAuthUri(String email, String secret) {
        return qrData(email, secret).getUri();
    }

    /** QR code as a data:image/png;base64 string the browser can show in an img tag. */
    public String qrCodeDataUri(String email, String secret) {
        try {
            byte[] image = qrGenerator.generate(qrData(email, secret));
            return Utils.getDataUriForImage(image, qrGenerator.getImageMimeType());
        } catch (QrGenerationException e) {
            throw new AppException("QR_ERROR", "Could not create the QR code", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public boolean verify(String secret, String code) {
        if (secret == null || code == null) {
            return false;
        }
        return codeVerifier.isValidCode(secret, code);
    }

    private QrData qrData(String email, String secret) {
        return new QrData.Builder()
                .label(email)
                .secret(secret)
                .issuer(properties.totpIssuer())
                .algorithm(HashingAlgorithm.SHA1)
                .digits(6)
                .period(30)
                .build();
    }
}
