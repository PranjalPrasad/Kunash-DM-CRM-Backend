package com.DM.CRM.repository;

import com.DM.CRM.entity.Invoice;
import com.DM.CRM.enums.InvoiceDocType;
import com.DM.CRM.enums.InvoiceStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    /** Row lock. Used when money is booked, so two payments on one invoice never run at the same moment. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select i from Invoice i where i.id = :id")
    Optional<Invoice> findByIdForUpdate(@Param("id") Long id);

    /**
     * Invoice list. allClients = true for the Owner (ids is ignored), otherwise pass ids (never empty, see ClientScope).
     * hideDrafts = true for client users, who must not see a draft.
     */
    @Query("select i from Invoice i where (:allClients = true or i.clientId in :ids) "
            + "and (:docType is null or i.docType = :docType) "
            + "and (:status is null or i.status = :status) "
            + "and (:hideDrafts = false or i.status <> com.DM.CRM.enums.InvoiceStatus.DRAFT) "
            + "and (:from is null or i.issueDate >= :from) "
            + "and (:to is null or i.issueDate <= :to) "
            + "and (:q is null or lower(i.number) like lower(concat('%', :q, '%')) "
            + "     or lower(i.billToName) like lower(concat('%', :q, '%')))")
    Page<Invoice> search(@Param("allClients") boolean allClients,
                         @Param("ids") Collection<Long> ids,
                         @Param("docType") InvoiceDocType docType,
                         @Param("status") InvoiceStatus status,
                         @Param("hideDrafts") boolean hideDrafts,
                         @Param("q") String q,
                         @Param("from") LocalDate from,
                         @Param("to") LocalDate to,
                         Pageable pageable);

    /** Same client, same type and same billing period, not cancelled: stops a double bill for one month. */
    boolean existsByClientIdAndDocTypeAndPeriodFromAndStatusNot(Long clientId, InvoiceDocType docType,
                                                                LocalDate periodFrom, InvoiceStatus status);

    /** Sent invoices whose due date has passed become Overdue. Safe to run again and again. */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Invoice i set i.status = com.DM.CRM.enums.InvoiceStatus.OVERDUE "
            + "where i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE "
            + "and i.status in (com.DM.CRM.enums.InvoiceStatus.SENT, com.DM.CRM.enums.InvoiceStatus.PARTIALLY_PAID) "
            + "and i.dueDate < :today")
    int markOverdue(@Param("today") LocalDate today);

    /** Money still to be received on invoices with one of the given statuses. Null when there are none. */
    @Query("select sum(i.netPayable - i.paidAmount) from Invoice i where (:allClients = true or i.clientId in :ids) "
            + "and i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE and i.status in :statuses")
    BigDecimal sumBalance(@Param("allClients") boolean allClients,
                          @Param("ids") Collection<Long> ids,
                          @Param("statuses") Collection<InvoiceStatus> statuses);

    @Query("select count(i) from Invoice i where (:allClients = true or i.clientId in :ids) "
            + "and i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE and i.status in :statuses")
    long countByStatuses(@Param("allClients") boolean allClients,
                         @Param("ids") Collection<Long> ids,
                         @Param("statuses") Collection<InvoiceStatus> statuses);

    /** Billed amount (with GST) of invoices issued between the two dates. Drafts and cancelled ones are left out. */
    @Query("select sum(i.total) from Invoice i where (:allClients = true or i.clientId in :ids) "
            + "and i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE "
            + "and i.status not in (com.DM.CRM.enums.InvoiceStatus.DRAFT, com.DM.CRM.enums.InvoiceStatus.CANCELLED) "
            + "and i.issueDate between :from and :to")
    BigDecimal sumInvoiced(@Param("allClients") boolean allClients,
                           @Param("ids") Collection<Long> ids,
                           @Param("from") LocalDate from,
                           @Param("to") LocalDate to);
}