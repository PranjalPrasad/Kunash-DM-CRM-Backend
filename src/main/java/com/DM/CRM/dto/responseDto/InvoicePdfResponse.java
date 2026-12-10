package com.DM.CRM.dto.responseDto;

/** The PDF bytes of one invoice and the file name to download it with. */
public record InvoicePdfResponse(String fileName, byte[] content) {
}