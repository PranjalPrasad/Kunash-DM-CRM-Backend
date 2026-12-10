package com.DM.CRM.dto.responseDto;

/** A CSV file for download. This is not JSON, so it is never wrapped in ApiResponse. */
public record LeadExportResponse(byte[] data, String fileName) {
}
