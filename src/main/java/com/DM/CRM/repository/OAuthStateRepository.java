package com.DM.CRM.repository;

import com.DM.CRM.entity.OAuthState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface OAuthStateRepository extends JpaRepository<OAuthState, Long> {

    Optional<OAuthState> findByState(String state);

    /** Clean-up of old rows (called from OAuthStateService.create). */
    void deleteByExpiresAtBefore(Instant time);
}
