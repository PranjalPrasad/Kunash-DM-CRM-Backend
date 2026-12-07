package com.DM.CRM.repository;
import com.DM.CRM.entity.MfaSecret;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MfaSecretRepository extends JpaRepository<MfaSecret, Long> {

    Optional<MfaSecret> findByUserId(Long userId);
}
