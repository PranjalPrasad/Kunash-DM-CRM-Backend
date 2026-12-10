package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.PaymentRequest;
import com.DM.CRM.dto.responseDto.InvoiceDetailResponse;
import com.DM.CRM.dto.responseDto.PaymentLinkResponse;

/** Step 15: money on an invoice. Owner and Accountant only. */
public interface PaymentService {

    /** Manual entry (bank, UPI, cash, cheque). The amount cannot be more than the balance. */
    InvoiceDetailResponse recordPayment(Long invoiceId, PaymentRequest request);

    /** Online payment link for the balance. Calls the payment provider (mock until Razorpay keys are given). */
    PaymentLinkResponse createLink(Long invoiceId);
}