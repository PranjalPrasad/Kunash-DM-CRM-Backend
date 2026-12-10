package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ReportFormat;
import com.DM.CRM.enums.ReportFrequency;
import com.DM.CRM.enums.ReportRange;

import java.time.Instant;
import java.time.LocalDate;

public record ReportScheduleResponse(
        Long id,
        Long clientId,
        String clientName,
        String name,
        ReportFrequency frequency,
        String frequencyLabel,
        Integer dayOfWeek,
        Integer dayOfMonth,
        ReportRange range,
        String rangeLabel,
        ReportFormat format,
        String recipients,
        boolean active,
        LocalDate nextRunOn,
        Instant lastRunAt,
        Instant createdAt) {
}
