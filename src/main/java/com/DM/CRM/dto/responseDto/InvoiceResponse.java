package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.InvoiceDocType;
import com.DM.CRM.enums.InvoiceStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/**
 * One row of the invoice list. clientName is the name printed on the invoice (a snapshot).
 * netPayable = total - tdsAmount. balanceAmount = netPayable - paidAmount (never below 0).
 * overdueDays is 0 unless the status is Overdue.
 */
public record InvoiceResponse(
        Long id,
        Long clientId,
        String clientName,
        InvoiceDocType docType,
        String docTypeLabel,
        String number,
        InvoiceStatus status,
        String statusLabel,
        LocalDate issueDate,
        LocalDate dueDate,
        LocalDate periodFrom,
        LocalDate periodTo,
        BigDecimal subtotal,
        BigDecimal gstAmount,
        BigDecimal total,
        BigDecimal tdsPercent,
        BigDecimal tdsAmount,
        BigDecimal netPayable,
        BigDecimal paidAmount,
        BigDecimal balanceAmount,
        long overdueDays,
        Long convertedFromId,
        Long convertedInvoiceId,
        Instant sentAt,
        Instant paidAt,
        Instant createdAt) {
}