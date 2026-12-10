package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ReportFormat;

import java.time.Instant;
import java.time.LocalDate;

public record ExportJobResponse(
        Long id,
        Long clientId,
        String clientName,
        Long campaignId,
        String reportType,
        ReportFormat format,
        LocalDate from,
        LocalDate to,
        String fileName,
        long fileSize,
        int rowCount,
        Instant createdAt) {
}
