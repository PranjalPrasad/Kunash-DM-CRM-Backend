package com.DM.CRM.repository;

import com.DM.CRM.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByInvoiceIdOrderByPaidOnAscIdAsc(Long invoiceId);

    Optional<Payment> findByExternalId(String externalId);

    /** Total received on one invoice. Null when nothing was paid. */
    @Query("select sum(p.amount) from Payment p where p.invoiceId = :invoiceId")
    BigDecimal sumByInvoiceId(@Param("invoiceId") Long invoiceId);

    /** Money received between two dates (paid-on date) for the clients in scope. Null when nothing was paid. */
    @Query("select sum(p.amount) from Payment p where (:allClients = true or p.clientId in :ids) "
            + "and p.paidOn between :from and :to")
    BigDecimal sumReceived(@Param("allClients") boolean allClients,
                           @Param("ids") Collection<Long> ids,
                           @Param("from") LocalDate from,
                           @Param("to") LocalDate to);
}