package com.DM.CRM.dto.responseDto;

/** A finished report file: the bytes, the file name and the content type to send. */
public record ReportFileResponse(String fileName, String contentType, byte[] content) {
}
