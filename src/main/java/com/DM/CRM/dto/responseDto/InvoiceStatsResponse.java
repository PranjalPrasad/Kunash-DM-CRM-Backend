package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/**
 * Cards on the invoices screen, for the clients the caller may see.
 * outstanding = balance of all sent invoices. overdue = the part of it that is past its due date.
 * invoicedThisMonth and receivedThisMonth use the issue date and the paid-on date of the current month.
 */
public record InvoiceStatsResponse(
        BigDecimal outstanding,
        long openCount,
        BigDecimal overdue,
        long overdueCount,
        long draftCount,
        BigDecimal invoicedThisMonth,
        BigDecimal receivedThisMonth) {
}