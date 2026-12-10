package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.InvoiceCancelRequest;
import com.DM.CRM.dto.requestDto.InvoiceGenerateRequest;
import com.DM.CRM.dto.requestDto.InvoiceRequest;
import com.DM.CRM.dto.requestDto.InvoiceUpdateRequest;
import com.DM.CRM.dto.responseDto.InvoiceDetailResponse;
import com.DM.CRM.dto.responseDto.InvoicePdfResponse;
import com.DM.CRM.dto.responseDto.InvoiceResponse;
import com.DM.CRM.dto.responseDto.InvoiceStatsResponse;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.enums.InvoiceDocType;
import com.DM.CRM.enums.InvoiceStatus;

import java.time.LocalDate;

/**
 * Step 15: tax invoices and proformas of the agency. Payments and payment links are in PaymentService.
 * Rule order in every method: role check, client access check, work, audit, notification.
 */
public interface InvoiceService {

    PageResponse<InvoiceResponse> list(Long clientId, InvoiceDocType docType, InvoiceStatus status, String q,
                                       LocalDate from, LocalDate to, int page, int size);

    InvoiceStatsResponse stats(Long clientId);

    InvoiceDetailResponse get(Long id);

    /** Typed by hand. A tax invoice starts as Draft, a proforma as Proforma. */
    InvoiceDetailResponse create(InvoiceRequest request);

    /** Lines come from the client's plan (plan price, monthly add-ons, optional setup fee). */
    InvoiceDetailResponse generate(InvoiceGenerateRequest request);

    InvoiceDetailResponse update(Long id, InvoiceUpdateRequest request);

    /** Draft becomes Sent and the client is told. Can be used again to remind. */
    InvoiceDetailResponse send(Long id);

    InvoiceDetailResponse cancel(Long id, InvoiceCancelRequest request);

    /** Proforma becomes Converted and a new Draft tax invoice with the same lines is created. */
    InvoiceDetailResponse convertProforma(Long id);

    InvoicePdfResponse pdf(Long id);

    /** Sent invoices past their due date become Overdue. No sign-in needed: for the scheduler (Step 18). */
    int markOverdue();
}