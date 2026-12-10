package com.DM.CRM.dto.responseDto;

/**
 * Answer of GET /clients/{id}/plan. current is the plan running today. upcoming is a change that starts later.
 * Both can be empty (a client without any plan).
 */
public record ClientPlanOverviewResponse(ClientPlanResponse current, ClientPlanResponse upcoming) {
}
