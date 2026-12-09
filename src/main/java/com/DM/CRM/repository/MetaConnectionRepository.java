package com.DM.CRM.repository;

import com.DM.CRM.entity.MetaConnection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface MetaConnectionRepository extends JpaRepository<MetaConnection, Long> {

    Optional<MetaConnection> findByClientIdAndPageId(Long clientId, String pageId);

    List<MetaConnection> findByOauthTokenId(Long oauthTokenId);

    @Query("select c from MetaConnection c where (:allClients = true or c.clientId in :ids) "
            + "and (:clientId is null or c.clientId = :clientId) order by c.id desc")
    List<MetaConnection> search(@Param("allClients") boolean allClients,
                                @Param("ids") Collection<Long> ids,
                                @Param("clientId") Long clientId);

    @Query("select count(c) from MetaConnection c where (:allClients = true or c.clientId in :ids) "
            + "and (:status is null or c.status = :status)")
    long countFor(@Param("allClients") boolean allClients,
                  @Param("ids") Collection<Long> ids,
                  @Param("status") com.DM.CRM.enums.IntegrationStatus status);
}
