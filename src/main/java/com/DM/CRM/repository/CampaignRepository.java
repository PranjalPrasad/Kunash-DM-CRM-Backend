package com.DM.CRM.repository;

import com.DM.CRM.entity.Campaign;
import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.enums.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    boolean existsByClientIdAndNameIgnoreCase(Long clientId, String name);

    boolean existsByClientIdAndNameIgnoreCaseAndIdNot(Long clientId, String name, Long id);

    boolean existsByIdAndClientId(Long id, Long clientId);

    /**
     * allClients = true for the Owner (ids is ignored). Everybody else passes the client ids they may open
     * (never an empty list: pass List.of(-1L)). hideDrafts = true for client users, who never see drafts.
     */
    @Query("select c from Campaign c where (:allClients = true or c.clientId in :ids) "
            + "and (:hideDrafts = false or c.status <> com.DM.CRM.enums.CampaignStatus.DRAFT) "
            + "and (:status is null or c.status = :status) "
            + "and (:platform is null or c.platform = :platform) "
            + "and (:q is null or lower(c.name) like lower(concat('%', :q, '%')))")
    Page<Campaign> search(@Param("allClients") boolean allClients,
                          @Param("ids") Collection<Long> ids,
                          @Param("hideDrafts") boolean hideDrafts,
                          @Param("status") CampaignStatus status,
                          @Param("platform") Platform platform,
                          @Param("q") String q,
                          Pageable pageable);

    /** Rows of [status, count] for the cards on top of the Campaigns screen. */
    @Query("select c.status, count(c) from Campaign c where (:allClients = true or c.clientId in :ids) "
            + "and (:hideDrafts = false or c.status <> com.DM.CRM.enums.CampaignStatus.DRAFT) "
            + "group by c.status")
    List<Object[]> countPerStatus(@Param("allClients") boolean allClients,
                                  @Param("ids") Collection<Long> ids,
                                  @Param("hideDrafts") boolean hideDrafts);

    /** Total budget of the campaigns with this status. Null when there are none. */
    @Query("select sum(c.budget) from Campaign c where (:allClients = true or c.clientId in :ids) and c.status = :status")
    BigDecimal sumBudget(@Param("allClients") boolean allClients,
                         @Param("ids") Collection<Long> ids,
                         @Param("status") CampaignStatus status);

    /** For CampaignStatusJob (Step 18): scheduled campaigns whose start date has come. */
    List<Campaign> findByStatusAndStartDateLessThanEqual(CampaignStatus status, LocalDate date);

    /** For CampaignStatusJob (Step 18): live or paused campaigns whose end date has passed. */
    List<Campaign> findByStatusInAndEndDateBefore(Collection<CampaignStatus> statuses, LocalDate date);
}
