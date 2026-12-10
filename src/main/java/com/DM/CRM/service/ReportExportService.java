package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.ExportJobResponse;
import com.DM.CRM.dto.responseDto.ReportFileResponse;

import java.time.LocalDate;
import java.util.List;

/**
 * Step 16: the performance report as a PDF, CSV or Excel file. Every download is written to the audit log
 * (category Data export) and to export_jobs.
 */
public interface ReportExportService {

    /** format is pdf, csv or xlsx (any letter case). The other values are the same as ReportService.performance. */
    ReportFileResponse export(Long clientId, Long campaignId, LocalDate from, LocalDate to, String format);

    /** The last 20 downloads of the signed-in user, newest first. */
    List<ExportJobResponse> recent();
}
