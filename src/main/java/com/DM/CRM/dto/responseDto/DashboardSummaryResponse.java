package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Answer of GET /dashboard/summary, for the clients the caller may open.
 * sections lists the blocks this role may see: campaigns, approvals, performance, leads, tasks, billing, activity.
 * Numbers of a block that is not in sections are 0 and the lists are empty, so the screen should hide that block.
 * last14Days has one row for every day, with zeros for days that have no numbers, so a chart has no gaps.
 */
public record DashboardSummaryResponse(
        LocalDate today,
        List<String> sections,
        long activeClients,
        long activeCampaigns,
        BigDecimal activeBudget,
        BigDecimal spendThisMonth,
        long leadsThisMonth,
        long openLeads,
        long followUpsDue,
        long creativesWaitingApproval,
        long campaignsWaitingApproval,
        long openTasks,
        long tasksDueToday,
        long overdueTasks,
        BigDecimal outstanding,
        BigDecimal overdueAmount,
        long overdueInvoiceCount,
        BigDecimal invoicedThisMonth,
        BigDecimal receivedThisMonth,
        List<ReportDayRowResponse> last14Days,
        List<DashboardApprovalResponse> approvalQueue,
        List<DashboardActivityResponse> recentActivity) {
}
