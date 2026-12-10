package com.DM.CRM.repository;

import com.DM.CRM.entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {

    List<InvoiceItem> findByInvoiceIdOrderBySortOrderAsc(Long invoiceId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from InvoiceItem it where it.invoiceId = :invoiceId")
    void deleteByInvoiceId(@Param("invoiceId") Long invoiceId);

    /** True when a setup fee was already billed to this client on an invoice that is not cancelled. */
    @Query("select count(it) > 0 from InvoiceItem it, Invoice i where it.invoiceId = i.id and i.clientId = :clientId "
            + "and i.docType = com.DM.CRM.enums.InvoiceDocType.INVOICE "
            + "and i.status <> com.DM.CRM.enums.InvoiceStatus.CANCELLED "
            + "and it.kind = com.DM.CRM.enums.InvoiceItemKind.SETUP")
    boolean setupFeeAlreadyBilled(@Param("clientId") Long clientId);
}