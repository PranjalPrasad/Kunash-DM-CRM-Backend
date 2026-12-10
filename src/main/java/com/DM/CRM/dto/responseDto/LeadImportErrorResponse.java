package com.DM.CRM.dto.responseDto;

/** A CSV row that was not imported. line is the line number in the file (the header is line 1). */
public record LeadImportErrorResponse(int line, String reason) {
}
