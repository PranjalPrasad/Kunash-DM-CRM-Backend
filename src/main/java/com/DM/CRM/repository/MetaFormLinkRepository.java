package com.DM.CRM.repository;

import com.DM.CRM.entity.MetaFormLink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface MetaFormLinkRepository extends JpaRepository<MetaFormLink, Long> {

    boolean existsByConnectionIdAndFormId(Long connectionId, String formId);

    /** The webhook sends only the form id. The link must be active. */
    Optional<MetaFormLink> findFirstByFormIdAndActiveTrueOrderByIdDesc(String formId);

    long countByConnectionId(Long connectionId);

    void deleteByConnectionId(Long connectionId);

    @Query("select l from MetaFormLink l where (:allClients = true or l.clientId in :ids) "
            + "and (:clientId is null or l.clientId = :clientId) order by l.id desc")
    List<MetaFormLink> search(@Param("allClients") boolean allClients,
                              @Param("ids") Collection<Long> ids,
                              @Param("clientId") Long clientId);

    @Query("select count(l) from MetaFormLink l where (:allClients = true or l.clientId in :ids) and l.active = true")
    long countActive(@Param("allClients") boolean allClients, @Param("ids") Collection<Long> ids);

    @Query("select coalesce(sum(l.leadsCount), 0) from MetaFormLink l where (:allClients = true or l.clientId in :ids)")
    long sumLeads(@Param("allClients") boolean allClients, @Param("ids") Collection<Long> ids);
}
