package com.DM.CRM.repository;

import com.DM.CRM.entity.PaymentLink;
import com.DM.CRM.enums.PaymentLinkStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentLinkRepository extends JpaRepository<PaymentLink, Long> {

    List<PaymentLink> findByInvoiceIdOrderByIdDesc(Long invoiceId);

    List<PaymentLink> findByInvoiceIdAndStatus(Long invoiceId, PaymentLinkStatus status);

    Optional<PaymentLink> findFirstByInvoiceIdAndStatusOrderByIdDesc(Long invoiceId, PaymentLinkStatus status);

    Optional<PaymentLink> findByExternalId(String externalId);
}