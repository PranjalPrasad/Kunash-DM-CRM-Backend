package com.DM.CRM.repository;

import com.DM.CRM.entity.InvoiceSequence;
import com.DM.CRM.enums.InvoiceDocType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface InvoiceSequenceRepository extends JpaRepository<InvoiceSequence, Long> {

    /** Locks the row until the surrounding transaction ends, so two invoices can never get the same number. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<InvoiceSequence> findByDocTypeAndFyLabel(InvoiceDocType docType, String fyLabel);

    /** Creates the row for a new financial year. INSERT IGNORE: two requests at the same moment cannot clash. */
    @Modifying(flushAutomatically = true)
    @Query(value = "insert ignore into invoice_sequences (doc_type, fy_label, last_number, created_at, updated_at) "
            + "values (:docType, :fyLabel, 0, utc_timestamp(6), utc_timestamp(6))", nativeQuery = true)
    void createIfMissing(@Param("docType") String docType, @Param("fyLabel") String fyLabel);
}