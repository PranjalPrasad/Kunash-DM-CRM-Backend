package com.DM.CRM.repository;

import com.DM.CRM.entity.CampaignMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CampaignMetricRepository extends JpaRepository<CampaignMetric, Long> {

    Optional<CampaignMetric> findByCampaignIdAndMetricDate(Long campaignId, LocalDate metricDate);

    /** Daily rows of one campaign, oldest first. Always pass both dates (never null). */
    @Query("select m from CampaignMetric m where m.campaignId = :campaignId "
            + "and m.metricDate >= :from and m.metricDate <= :to order by m.metricDate asc")
    List<CampaignMetric> findRange(@Param("campaignId") Long campaignId,
                                   @Param("from") LocalDate from,
                                   @Param("to") LocalDate to);

    /**
     * Rows of [campaignId, spend, impressions, clicks, leads, conversions] added up over all days,
     * for a list of campaigns (one query for the whole page).
     */
    @Query("select m.campaignId, sum(m.spend), sum(m.impressions), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m where m.campaignId in :ids group by m.campaignId")
    List<Object[]> totalsPerCampaign(@Param("ids") Collection<Long> ids);

    /** Total spend of every campaign the caller may open. Null when there are no rows. */
    @Query("select sum(m.spend) from CampaignMetric m where (:allClients = true or m.clientId in :ids)")
    BigDecimal totalSpend(@Param("allClients") boolean allClients, @Param("ids") Collection<Long> ids);
}
