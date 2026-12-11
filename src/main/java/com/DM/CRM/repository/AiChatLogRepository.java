package com.DM.CRM.repository;

import com.DM.CRM.entity.AiChatLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;

public interface AiChatLogRepository extends JpaRepository<AiChatLog, Long> {

    /** Questions of one user since a moment. Used for the daily limit. */
    long countByUserIdAndCreatedAtGreaterThanEqual(Long userId, Instant since);
}