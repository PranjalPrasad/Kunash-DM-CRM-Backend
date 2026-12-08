package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.CreativeCommentRequest;
import com.DM.CRM.dto.requestDto.CreativeDecisionRequest;
import com.DM.CRM.dto.requestDto.CreativeRequest;
import com.DM.CRM.dto.requestDto.CreativeUpdateRequest;
import com.DM.CRM.dto.requestDto.CreativeVersionRequest;
import com.DM.CRM.dto.responseDto.CreativeCommentResponse;
import com.DM.CRM.dto.responseDto.CreativeDetailResponse;
import com.DM.CRM.dto.responseDto.CreativeHistoryResponse;
import com.DM.CRM.dto.responseDto.CreativeResponse;
import com.DM.CRM.dto.responseDto.CreativeStatsResponse;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.enums.CreativeFormat;
import com.DM.CRM.enums.CreativeStatus;

import java.util.Collection;
import java.util.List;

public interface CreativeService {

    PageResponse<CreativeResponse> list(Long clientId, CreativeStatus status, CreativeFormat format, Long campaignId,
                                        String q, String sort, int page, int size);

    CreativeStatsResponse stats(Long clientId);

    CreativeDetailResponse get(Long id);

    CreativeResponse create(CreativeRequest request);

    CreativeResponse update(Long id, CreativeUpdateRequest request);

    CreativeResponse newVersion(Long id, CreativeVersionRequest request);

    CreativeResponse submit(Long id);

    CreativeResponse approve(Long id, CreativeDecisionRequest request);

    CreativeResponse requestChanges(Long id, CreativeDecisionRequest request);

    void remind(Long id);

    CreativeCommentResponse addComment(Long id, CreativeCommentRequest request);

    List<CreativeHistoryResponse> history(Long id);

    /**
     * For Step 12 (campaigns). Throws 409 when any of the creatives is not APPROVED, 404 when one does not belong
     * to the client. Call it before a campaign is approved, scheduled or published.
     */
    void assertApprovedForPublish(Long clientId, Collection<Long> creativeIds);
}