package com.DM.CRM.dto.responseDto;

/** A label with a count, for example a lead source and how many leads came from it. */
public record ReportCountResponse(String label, long count) {
}
