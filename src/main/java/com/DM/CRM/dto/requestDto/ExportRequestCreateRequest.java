package com.DM.CRM.dto.requestDto;

/** Body of POST /settings/export-requests. clientId empty = export every client. The body itself may be left out. */
public record ExportRequestCreateRequest(Long clientId) {
}
