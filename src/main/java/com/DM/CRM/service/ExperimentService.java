package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.ExperimentRequest;
import com.DM.CRM.dto.requestDto.ExperimentStatsRequest;
import com.DM.CRM.dto.requestDto.ExperimentWinnerRequest;
import com.DM.CRM.dto.requestDto.LearningRequest;
import com.DM.CRM.dto.responseDto.ExperimentResponse;
import com.DM.CRM.dto.responseDto.LearningResponse;
import com.DM.CRM.dto.responseDto.PageResponse;

import java.util.List;

/**
 * Step 12: A/B experiments on a campaign and the learnings of a client. Agency staff only.
 */
public interface ExperimentService {

    List<ExperimentResponse> list(Long campaignId);

    ExperimentResponse create(Long campaignId, ExperimentRequest request);

    /** Saves the totals so far of each variant. Only while the experiment is Running. */
    ExperimentResponse updateStats(Long id, ExperimentStatsRequest request);

    /** Completes the experiment, saves a learning, writes the audit log. */
    ExperimentResponse declareWinner(Long id, ExperimentWinnerRequest request);

    PageResponse<LearningResponse> listLearnings(Long clientId, int page, int size);

    LearningResponse addLearning(Long clientId, LearningRequest request);
}
