package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.TaskLogKind;

import java.time.Instant;

public record TaskLogResponse(
        Long id,
        TaskLogKind kind,
        String text,
        Long byId,
        String byName,
        Instant createdAt) {
}