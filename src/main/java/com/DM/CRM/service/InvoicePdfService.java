package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.InvoiceDetailResponse;

/**
 * Makes the PDF of one invoice or proforma from its detail. It checks nothing about who is asking:
 * InvoiceService.pdf() does the role and client access checks first.
 */
public interface InvoicePdfService {

    byte[] render(InvoiceDetailResponse invoice);
}