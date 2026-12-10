package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.ClientPlanRequest;
import com.DM.CRM.dto.responseDto.ClientPlanOverviewResponse;

/** Step 14: which plan a client is on, with the custom price or discount and the monthly add-ons. */
public interface ClientPlanService {

    ClientPlanOverviewResponse get(Long clientId);

    /** Gives the client a plan from the start date. Old periods are kept as history. */
    ClientPlanOverviewResponse assign(Long clientId, ClientPlanRequest request);
}
