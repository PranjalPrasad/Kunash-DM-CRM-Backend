package com.DM.CRM.repository;

import com.DM.CRM.entity.CampaignMetric;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/**
 * Read-only SQL totals for Reports and Dashboard. It extends Repository (not JpaRepository), so it has no save or delete.
 * Every query takes the client scope: allClients = true for the Owner (ids is ignored), otherwise ids of the clients
 * the caller may open (never empty, see ClientScope). Dates are included on both ends.
 * An aggregate over no rows gives one row of nulls, so the callers treat null as 0.
 */
public interface ReportQueryRepository extends Repository<CampaignMetric, Long> {

    /** One row: [spend, impressions, clicks, leads, conversions]. campaignId is optional. */
    @Query("select sum(m.spend), sum(m.impressions), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m where (:allClients = true or m.clientId in :ids) "
            + "and (:campaignId is null or m.campaignId = :campaignId) "
            + "and m.metricDate between :from and :to")
    List<Object[]> totals(@Param("allClients") boolean allClients,
                          @Param("ids") Collection<Long> ids,
                          @Param("campaignId") Long campaignId,
                          @Param("from") LocalDate from,
                          @Param("to") LocalDate to);

    /** Rows of [clientId, spend, impressions, clicks, leads, conversions], biggest spend first. */
    @Query("select m.clientId, sum(m.spend), sum(m.impressions), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m where (:allClients = true or m.clientId in :ids) "
            + "and (:campaignId is null or m.campaignId = :campaignId) "
            + "and m.metricDate between :from and :to "
            + "group by m.clientId order by sum(m.spend) desc")
    List<Object[]> perClient(@Param("allClients") boolean allClients,
                             @Param("ids") Collection<Long> ids,
                             @Param("campaignId") Long campaignId,
                             @Param("from") LocalDate from,
                             @Param("to") LocalDate to);

    /** Rows of [campaignId, spend, impressions, clicks, leads, conversions], biggest spend first. */
    @Query("select m.campaignId, sum(m.spend), sum(m.impressions), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m where (:allClients = true or m.clientId in :ids) "
            + "and (:campaignId is null or m.campaignId = :campaignId) "
            + "and m.metricDate between :from and :to "
            + "group by m.campaignId order by sum(m.spend) desc")
    List<Object[]> perCampaign(@Param("allClients") boolean allClients,
                               @Param("ids") Collection<Long> ids,
                               @Param("campaignId") Long campaignId,
                               @Param("from") LocalDate from,
                               @Param("to") LocalDate to);

    /** Rows of [platform, spend, impressions, clicks, leads, conversions], biggest spend first. */
    @Query("select c.platform, sum(m.spend), sum(m.impressions), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m, Campaign c where m.campaignId = c.id "
            + "and (:allClients = true or m.clientId in :ids) "
            + "and (:campaignId is null or m.campaignId = :campaignId) "
            + "and m.metricDate between :from and :to "
            + "group by c.platform order by sum(m.spend) desc")
    List<Object[]> perPlatform(@Param("allClients") boolean allClients,
                               @Param("ids") Collection<Long> ids,
                               @Param("campaignId") Long campaignId,
                               @Param("from") LocalDate from,
                               @Param("to") LocalDate to);

    /** Rows of [date, spend, impressions, reach, clicks, leads, conversions], oldest day first. Days without numbers have no row. */
    @Query("select m.metricDate, sum(m.spend), sum(m.impressions), sum(m.reach), sum(m.clicks), sum(m.leads), sum(m.conversions) "
            + "from CampaignMetric m where (:allClients = true or m.clientId in :ids) "
            + "and (:campaignId is null or m.campaignId = :campaignId) "
            + "and m.metricDate between :from and :to "
            + "group by m.metricDate order by m.metricDate asc")
    List<Object[]> perDay(@Param("allClients") boolean allClients,
                          @Param("ids") Collection<Long> ids,
                          @Param("campaignId") Long campaignId,
                          @Param("from") LocalDate from,
                          @Param("to") LocalDate to);

    /** Total spend between two dates. Null when there are no rows. */
    @Query("select sum(m.spend) from CampaignMetric m where (:allClients = true or m.clientId in :ids) "
            + "and m.metricDate between :from and :to")
    BigDecimal sumSpend(@Param("allClients") boolean allClients,
                        @Param("ids") Collection<Long> ids,
                        @Param("from") LocalDate from,
                        @Param("to") LocalDate to);

    /**
     * Leads received in [fromTime, toTime) as rows of [stageKind, count]. Test leads are left out.
     * Used for received, open, won and lost counts.
     */
    @Query("select s.kind, count(l) from Lead l, PipelineStage s where l.stageId = s.id and l.test = false "
            + "and (:allClients = true or l.clientId in :ids) "
            + "and (:campaignId is null or l.campaignId = :campaignId) "
            + "and l.receivedAt >= :fromTime and l.receivedAt < :toTime "
            + "group by s.kind")
    List<Object[]> leadsByKind(@Param("allClients") boolean allClients,
                               @Param("ids") Collection<Long> ids,
                               @Param("campaignId") Long campaignId,
                               @Param("fromTime") Instant fromTime,
                               @Param("toTime") Instant toTime);

    /** Leads received in [fromTime, toTime) as rows of [source, count]. Test leads are left out. */
    @Query("select l.source, count(l) from Lead l where l.test = false "
            + "and (:allClients = true or l.clientId in :ids) "
            + "and (:campaignId is null or l.campaignId = :campaignId) "
            + "and l.receivedAt >= :fromTime and l.receivedAt < :toTime "
            + "group by l.source order by count(l) desc")
    List<Object[]> leadsBySource(@Param("allClients") boolean allClients,
                                 @Param("ids") Collection<Long> ids,
                                 @Param("campaignId") Long campaignId,
                                 @Param("fromTime") Instant fromTime,
                                 @Param("toTime") Instant toTime);

    /**
     * One row: [balance, count] of tax invoices that are sent, partly paid or overdue AND whose due date is before today.
     * Works from the due date, so it is right even before the nightly job has marked them Overdue. Dashboard only reads.
     */
    @Query("select sum(i.netPayable - i.paidAmount), count(i) from Invoice i "
            + "where (:allClients = true or i.clientId in :ids) "
            + "and i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE "
            + "and i.status in (com.DM.CRM.enums.InvoiceStatus.SENT, com.DM.CRM.enums.InvoiceStatus.PARTIALLY_PAID, "
            + "com.DM.CRM.enums.InvoiceStatus.OVERDUE) "
            + "and i.dueDate < :today")
    List<Object[]> overdueInvoices(@Param("allClients") boolean allClients,
                                   @Param("ids") Collection<Long> ids,
                                   @Param("today") LocalDate today);
}
