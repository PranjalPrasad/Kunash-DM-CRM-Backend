package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.CampaignCreativesRequest;
import com.DM.CRM.dto.requestDto.CampaignDecisionRequest;
import com.DM.CRM.dto.requestDto.CampaignRequest;
import com.DM.CRM.dto.requestDto.CampaignUpdateRequest;
import com.DM.CRM.dto.responseDto.CampaignDetailResponse;
import com.DM.CRM.dto.responseDto.CampaignResponse;
import com.DM.CRM.dto.responseDto.CampaignStatsResponse;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.enums.Platform;

/**
 * Step 12: campaigns up to the client's approval and scheduling.
 * Going live, pausing and completing are in CampaignPublishService.
 */
public interface CampaignService {

    PageResponse<CampaignResponse> list(Long clientId, CampaignStatus status, Platform platform, String q,
                                        String sort, int page, int size);

    CampaignStatsResponse stats(Long clientId);

    CampaignDetailResponse get(Long id);

    CampaignResponse create(CampaignRequest request);

    CampaignResponse update(Long id, CampaignUpdateRequest request);

    /** Replaces the list of creatives. After Draft every creative must be Approved. */
    CampaignDetailResponse setCreatives(Long id, CampaignCreativesRequest request);

    /** Draft to Waiting for approval. Every creative must be Approved already. */
    CampaignResponse submitForApproval(Long id);

    /** Waiting for approval to Approved. */
    CampaignResponse approve(Long id, CampaignDecisionRequest request);

    /** Waiting for approval back to Draft, with a reason. */
    CampaignResponse requestChanges(Long id, CampaignDecisionRequest request);

    /** Approved to Scheduled. The daily job (Step 18) makes it Active on the start date. */
    CampaignResponse schedule(Long id);
}
