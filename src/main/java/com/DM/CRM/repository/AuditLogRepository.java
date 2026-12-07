package com.DM.CRM.repository;

import com.DM.CRM.entity.AuditLog;
import com.DM.CRM.enums.AuditCategory;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

/**
 * Only insert and read methods. It extends Repository (not JpaRepository) so that no delete,
 * deleteAll or update-style method exists at all.
 */
public interface AuditLogRepository extends Repository<AuditLog, Long> {

    AuditLog save(AuditLog auditLog);

    Optional<AuditLog> findById(Long id);

    Page<AuditLog> findAll(Pageable pageable);

    /**
     * Last row of the chain. Locked so two requests cannot both build on the same previous hash.
     * Call inside a transaction.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<AuditLog> findFirstByOrderByIdDesc();

    @Query("select a from AuditLog a where "
            + "(:category is null or a.category = :category) "
            + "and (:userId is null or a.actorUserId = :userId) "
            + "and (:clientId is null or a.clientId = :clientId) "
            + "and (:fromTime is null or a.createdAt >= :fromTime) "
            + "and (:toTime is null or a.createdAt < :toTime)")
    Page<AuditLog> search(@Param("category") AuditCategory category,
                          @Param("userId") Long userId,
                          @Param("clientId") Long clientId,
                          @Param("fromTime") Instant fromTime,
                          @Param("toTime") Instant toTime,
                          Pageable pageable);
}
