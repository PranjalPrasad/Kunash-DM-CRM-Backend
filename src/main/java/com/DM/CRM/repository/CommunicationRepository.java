package com.DM.CRM.repository;
import com.DM.CRM.entity.Communication;
import com.DM.CRM.enums.CommunicationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CommunicationRepository extends JpaRepository<Communication, Long> {

    /** Timeline of one client, newest first. Always filtered by clientId. */
    @Query("select c from Communication c where c.clientId = :clientId "
            + "and (:type is null or c.type = :type) "
            + "and (:q is null or lower(c.title) like lower(concat('%', :q, '%')) "
            + "     or lower(c.detail) like lower(concat('%', :q, '%')) "
            + "     or lower(c.changeText) like lower(concat('%', :q, '%'))) "
            + "order by c.commDate desc, c.id desc")
    Page<Communication> search(@Param("clientId") Long clientId,
                               @Param("type") CommunicationType type,
                               @Param("q") String q,
                               Pageable pageable);

    long countByClientId(Long clientId);

    long countByClientIdAndType(Long clientId, CommunicationType type);

    List<Communication> findByClientIdAndTypeAndDoneFalse(Long clientId, CommunicationType type);

    Optional<Communication> findFirstByClientIdOrderByCommDateDescIdDesc(Long clientId);
}
