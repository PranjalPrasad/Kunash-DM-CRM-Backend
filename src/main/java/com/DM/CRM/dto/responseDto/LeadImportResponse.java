package com.DM.CRM.dto.responseDto;

import java.util.List;

/**
 * Result of a CSV import. total = data rows read. errors lists at most the first 20 rows that were skipped
 * (invalid) so the screen can show them. duplicates were skipped because the phone or Meta lead id already exists.
 */
public record LeadImportResponse(
        int total,
        int imported,
        int duplicates,
        int invalid,
        List<LeadImportErrorResponse> errors) {
}
