package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.ReportScheduleRequest;
import com.DM.CRM.dto.responseDto.ReportScheduleResponse;

import java.util.List;

/**
 * Step 16: saved reports that are emailed on a schedule. The sending itself is ScheduledReportJob (Step 18).
 */
public interface ReportScheduleService {

    List<ReportScheduleResponse> list(Long clientId);

    ReportScheduleResponse create(ReportScheduleRequest request);

    void delete(Long id);
}
