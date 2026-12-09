package com.DM.CRM.service;

import com.DM.CRM.entity.OAuthState;
import com.DM.CRM.enums.Platform;
import com.DM.CRM.exception.ValidationException;
import com.DM.CRM.repository.OAuthStateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;

/**
 * Creates and checks the random "state" value of an OAuth login. It stops fake callbacks:
 * a state is valid once, for 10 minutes, for the platform it was made for.
 */
@Service
@Transactional
public class OAuthStateService {

    private static final int MINUTES_VALID = 10;

    private final OAuthStateRepository repository;
    private final SecureRandom random = new SecureRandom();

    public OAuthStateService(OAuthStateRepository repository) {
        this.repository = repository;
    }

    public String create(Long clientId, Long userId, Platform platform) {
        repository.deleteByExpiresAtBefore(Instant.now().minus(1, ChronoUnit.DAYS));
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        OAuthState row = new OAuthState();
        row.setState(Base64.getUrlEncoder().withoutPadding().encodeToString(bytes));
        row.setClientId(clientId);
        row.setUserId(userId);
        row.setPlatform(platform);
        row.setExpiresAt(Instant.now().plus(MINUTES_VALID, ChronoUnit.MINUTES));
        row.setUsed(false);
        return repository.save(row).getState();
    }

    /**
     * Marks the state as used and returns it. Throws ValidationException when it is unknown, used, expired or for
     * another platform. noRollbackFor: the public callback catches this error and still has to save its log line.
     */
    @Transactional(noRollbackFor = ValidationException.class)
    public OAuthState consume(String state, Platform platform) {
        if (state == null || state.isBlank()) {
            throw new ValidationException("Login state is missing");
        }
        OAuthState row = repository.findByState(state).orElseThrow(() -> new ValidationException("Login state is not valid"));
        if (row.isUsed() || row.getPlatform() != platform || row.getExpiresAt().isBefore(Instant.now())) {
            throw new ValidationException("Login state is expired or already used");
        }
        row.setUsed(true);
        return repository.save(row);
    }
}

