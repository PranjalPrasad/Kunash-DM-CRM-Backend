package com.DM.CRM.repository;
import com.DM.CRM.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenHash(String tokenHash);

    /** Sign the user out everywhere (used when a revoked token is presented again). */
    @Modifying(clearAutomatically = true)
    @Query("update RefreshToken t set t.revoked = true where t.userId = :userId and t.revoked = false")
    int revokeAllForUser(@Param("userId") Long userId);

    /** For a cleanup scheduler job later. */
    @Modifying
    @Query("delete from RefreshToken t where t.absoluteExpiresAt < :now")
    int deleteExpired(@Param("now") Instant now);
}
