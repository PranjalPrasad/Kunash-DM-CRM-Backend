package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.ReportPerformanceResponse;

import java.time.LocalDate;

/**
 * Step 16: performance report. Only totals read from the daily campaign numbers and the leads table.
 */
public interface ReportService {

    /**
     * clientId and campaignId are optional. With no clientId the Owner sees every client and everybody else sees
     * the clients assigned to them. from and to are optional: the default is the last 30 days ending today.
     * A report can cover at most 366 days.
     */
    ReportPerformanceResponse performance(Long clientId, Long campaignId, LocalDate from, LocalDate to);
}
