package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.InvoiceDocType;
import com.DM.CRM.enums.InvoiceStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * One invoice with its lines, payments and payment links. Everything in InvoiceResponse plus the billing
 * details, the GST split (cgst + sgst inside the state, igst for another state) and the amount in words.
 */
public record InvoiceDetailResponse(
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
        String billToGstin,
        String billToAddress,
        String billToState,
        String billToEmail,
        String billToPhone,
        BigDecimal subtotal,
        BigDecimal gstAmount,
        BigDecimal cgstAmount,
        BigDecimal sgstAmount,
        BigDecimal igstAmount,
        BigDecimal total,
        BigDecimal tdsPercent,
        BigDecimal tdsAmount,
        BigDecimal netPayable,
        BigDecimal paidAmount,
        BigDecimal balanceAmount,
        long overdueDays,
        String amountInWords,
        String notes,
        String cancelReason,
        Instant cancelledAt,
        Long convertedFromId,
        Long convertedInvoiceId,
        Instant sentAt,
        Instant paidAt,
        Instant createdAt,
        List<InvoiceItemResponse> items,
        List<PaymentResponse> payments,
        List<PaymentLinkResponse> paymentLinks) {
}