package com.DM.CRM.repository;

import com.DM.CRM.entity.OAuthToken;
import com.DM.CRM.enums.IntegrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface OAuthTokenRepository extends JpaRepository<OAuthToken, Long> {

    Optional<OAuthToken> findByIdAndClientId(Long id, Long clientId);

    /** For TokenExpiryJob (Step 18): connected tokens that end before the given time. */
    List<OAuthToken> findByStatusAndExpiresAtBefore(IntegrationStatus status, Instant before);
}
