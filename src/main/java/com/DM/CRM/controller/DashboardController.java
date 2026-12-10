package com.DM.CRM.controller;

import com.DM.CRM.dto.responseDto.ApiResponse;
import com.DM.CRM.dto.responseDto.DashboardSummaryResponse;
import com.DM.CRM.service.DashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Step 16 endpoint: Dashboard summary. Read only. Every signed-in role may call it;
 * the answer only holds the blocks that role may open (see "sections").
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    @PreAuthorize("isAuthenticated()")
    public ApiResponse<DashboardSummaryResponse> summary(@RequestParam(required = false) Long clientId) {
        return ApiResponse.success(dashboardService.summary(clientId));
    }
}
