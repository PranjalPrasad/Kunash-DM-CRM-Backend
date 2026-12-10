package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.InvoiceItemKind;

import java.math.BigDecimal;

/** lineTotal is before GST. amountWithGst = lineTotal + gstAmount. */
public record InvoiceItemResponse(
        Long id,
        int sortOrder,
        InvoiceItemKind kind,
        String kindLabel,
        String description,
        String sacCode,
        BigDecimal quantity,
        BigDecimal unitPrice,
        BigDecimal gstPercent,
        BigDecimal lineTotal,
        BigDecimal gstAmount,
        BigDecimal amountWithGst) {
}