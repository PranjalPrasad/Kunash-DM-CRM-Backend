package com.DM.CRM.repository;

import com.DM.CRM.entity.IntegrationLog;
import com.DM.CRM.enums.IntegrationLogStatus;
import com.DM.CRM.enums.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Collection;

public interface IntegrationLogRepository extends JpaRepository<IntegrationLog, Long> {

    /** Newest first. Lines with no client (clientId null) are shown to the Owner only (allClients = true). */
    @Query("select l from IntegrationLog l where l.platform = :platform and "
            + "((:allClients = true and (:clientId is null or l.clientId = :clientId)) "
            + "or (:allClients = false and l.clientId in :ids and (:clientId is null or l.clientId = :clientId))) "
            + "order by l.id desc")
    Page<IntegrationLog> search(@Param("platform") Platform platform,
                                @Param("allClients") boolean allClients,
                                @Param("ids") Collection<Long> ids,
                                @Param("clientId") Long clientId,
                                Pageable pageable);

    @Query("select count(l) from IntegrationLog l where l.platform = :platform and l.status = :status "
            + "and l.createdAt >= :since and (:allClients = true or l.clientId in :ids)")
    long countSince(@Param("platform") Platform platform,
                    @Param("status") IntegrationLogStatus status,
                    @Param("since") Instant since,
                    @Param("allClients") boolean allClients,
                    @Param("ids") Collection<Long> ids);
}
