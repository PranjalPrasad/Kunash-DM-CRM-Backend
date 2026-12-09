package com.DM.CRM.repository;

import com.DM.CRM.entity.AdAccount;
import com.DM.CRM.enums.Platform;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface AdAccountRepository extends JpaRepository<AdAccount, Long> {

    Optional<AdAccount> findByClientIdAndPlatformAndExternalId(Long clientId, Platform platform, String externalId);

    /** allClients = true for the Owner (ids ignored). Others pass the client ids they may open (never empty). */
    @Query("select a from AdAccount a where a.platform = :platform and (:allClients = true or a.clientId in :ids) "
            + "and (:clientId is null or a.clientId = :clientId) order by a.id desc")
    List<AdAccount> search(@Param("platform") Platform platform,
                           @Param("allClients") boolean allClients,
                           @Param("ids") Collection<Long> ids,
                           @Param("clientId") Long clientId);

    List<AdAccount> findByOauthTokenId(Long oauthTokenId);
}
