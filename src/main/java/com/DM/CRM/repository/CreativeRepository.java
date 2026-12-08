package com.DM.CRM.repository;

import com.DM.CRM.entity.Creative;
import com.DM.CRM.enums.CreativeFormat;
import com.DM.CRM.enums.CreativeStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface CreativeRepository extends JpaRepository<Creative, Long> {

    /** Used by the price change chain: creatives of this client that show this product. */
    List<Creative> findByClientIdAndProductIdAndStatusIn(Long clientId, Long productId, Collection<CreativeStatus> statuses);

    List<Creative> findByClientIdAndIdIn(Long clientId, Collection<Long> ids);

    /**
     * allClients = true for the Owner (ids is ignored). Everybody else passes the client ids they may open
     * (never an empty list: pass List.of(-1L)). hideDrafts = true for client users, who never see drafts.
     */
    @Query("select c from Creative c where (:allClients = true or c.clientId in :ids) "
            + "and (:hideDrafts = false or c.status <> com.DM.CRM.enums.CreativeStatus.DRAFT) "
            + "and (:status is null or c.status = :status) "
            + "and (:format is null or c.format = :format) "
            + "and (:campaignId is null or c.campaignId = :campaignId) "
            + "and (:q is null or lower(c.title) like lower(concat('%', :q, '%')))")
    Page<Creative> search(@Param("allClients") boolean allClients,
                          @Param("ids") Collection<Long> ids,
                          @Param("hideDrafts") boolean hideDrafts,
                          @Param("status") CreativeStatus status,
                          @Param("format") CreativeFormat format,
                          @Param("campaignId") Long campaignId,
                          @Param("q") String q,
                          Pageable pageable);

    /** Rows of [status, count] for the cards on top of the Creatives screen. */
    @Query("select c.status, count(c) from Creative c where (:allClients = true or c.clientId in :ids) "
            + "and (:hideDrafts = false or c.status <> com.DM.CRM.enums.CreativeStatus.DRAFT) "
            + "group by c.status")
    List<Object[]> countPerStatus(@Param("allClients") boolean allClients,
                                  @Param("ids") Collection<Long> ids,
                                  @Param("hideDrafts") boolean hideDrafts);
}