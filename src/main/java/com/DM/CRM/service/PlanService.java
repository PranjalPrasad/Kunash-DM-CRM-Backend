package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.PlanRequest;
import com.DM.CRM.dto.requestDto.PlanUpdateRequest;
import com.DM.CRM.dto.responseDto.PlanPriceResponse;
import com.DM.CRM.dto.responseDto.PlanResponse;

import java.util.List;

/**
 * Step 14: agency plans (Starter to Enterprise). Prices have a start date, so a change can be scheduled
 * for a future day and never reaches back to old invoices.
 */
public interface PlanService {

    List<PlanResponse> list(boolean includeInactive);

    PlanResponse get(Long id);

    /** Every price the plan ever had or will have, newest start first. */
    List<PlanPriceResponse> priceHistory(Long id);

    PlanResponse create(PlanRequest request);

    PlanResponse update(Long id, PlanUpdateRequest request);
}
