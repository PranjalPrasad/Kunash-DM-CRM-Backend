package com.DM.CRM.repository;

import com.DM.CRM.entity.ExportRequest;
import com.DM.CRM.enums.ExportStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface ExportRequestRepository extends JpaRepository<ExportRequest, Long> {

    /** Requests of one user, newest first. createdBy is the user id (see BaseEntity). */
    List<ExportRequest> findByCreatedByOrderByIdDesc(Long userId, Pageable pageable);

    /** How many requests a user made since a moment. Used for the daily limit. */
    long countByCreatedByAndCreatedAtGreaterThanEqual(Long userId, Instant since);

    /** For ExportCleanupJob (Step 18): ready files whose time is over. */
    List<ExportRequest> findByStatusAndExpiresAtBefore(ExportStatus status, Instant time);
}
