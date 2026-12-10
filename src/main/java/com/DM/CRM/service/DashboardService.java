package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.DashboardSummaryResponse;

/**
 * Step 16: read-only summary for the Dashboard screen. It changes nothing.
 */
public interface DashboardService {

    /** clientId is optional. Without it: the Owner sees every client, everybody else the clients assigned to them. */
    DashboardSummaryResponse summary(Long clientId);
}
