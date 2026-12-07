package com.DM.CRM.security;
import com.DM.CRM.config.SecurityProperties;
import com.DM.CRM.exception.AppException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES-256-GCM encrypt and decrypt with the key from TOKEN_CRYPTO_KEY (base64 of 32 bytes).
 * Used now for TOTP secrets. Step 11 reuses it for ad-account OAuth tokens.
 * Stored format: base64( 12-byte IV + cipher text ).
 */
@Service
public class TokenCryptoService {

    private static final int IV_LENGTH = 12;
    private static final int TAG_BITS = 128;

    private final SecretKey key;
    private final SecureRandom secureRandom = new SecureRandom();

    public TokenCryptoService(SecurityProperties properties) {
        String encoded = properties.tokenCryptoKey();
        if (encoded == null || encoded.isBlank()) {
            throw new IllegalStateException("app.security.token-crypto-key must be set (TOKEN_CRYPTO_KEY)");
        }
        byte[] keyBytes = Base64.getDecoder().decode(encoded.trim());
        if (keyBytes.length != 32) {
            throw new IllegalStateException("TOKEN_CRYPTO_KEY must be base64 of exactly 32 bytes");
        }
        this.key = new SecretKeySpec(keyBytes, "AES");
    }

    public String encrypt(String plainText) {
        try {
            byte[] iv = new byte[IV_LENGTH];
            secureRandom.nextBytes(iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(TAG_BITS, iv));
            byte[] cipherText = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            ByteBuffer buffer = ByteBuffer.allocate(iv.length + cipherText.length);
            buffer.put(iv);
            buffer.put(cipherText);
            return Base64.getEncoder().encodeToString(buffer.array());
        } catch (GeneralSecurityException e) {
            throw new AppException("CRYPTO_ERROR", "Could not encrypt data", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public String decrypt(String stored) {
        try {
            byte[] all = Base64.getDecoder().decode(stored);
            ByteBuffer buffer = ByteBuffer.wrap(all);
            byte[] iv = new byte[IV_LENGTH];
            buffer.get(iv);
            byte[] cipherText = new byte[buffer.remaining()];
            buffer.get(cipherText);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(TAG_BITS, iv));
            return new String(cipher.doFinal(cipherText), StandardCharsets.UTF_8);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new AppException("CRYPTO_ERROR", "Could not decrypt data", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
