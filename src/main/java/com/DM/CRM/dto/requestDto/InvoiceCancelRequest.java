package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body of POST /invoices/{id}/cancel. The reason is kept on the invoice and in the audit log. */
public record InvoiceCancelRequest(@NotBlank @Size(max = 300) String reason) {
}