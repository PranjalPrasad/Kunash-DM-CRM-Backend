package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.ReportFormat;
import com.DM.CRM.enums.ReportFrequency;
import com.DM.CRM.enums.ReportRange;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Body of POST /reports/schedules.
 * WEEKLY needs dayOfWeek (1 = Monday to 7 = Sunday). MONTHLY needs dayOfMonth (1 to 28). DAILY needs neither.
 * recipients: up to 5 email addresses separated by comma.
 */
public record ReportScheduleRequest(
        @NotNull Long clientId,
        @NotBlank @Size(max = 120) String name,
        @NotNull ReportFrequency frequency,
        @Min(1) @Max(7) Integer dayOfWeek,
        @Min(1) @Max(28) Integer dayOfMonth,
        @NotNull ReportRange range,
        @NotNull ReportFormat format,
        @NotBlank @Size(max = 500) String recipients) {
}
