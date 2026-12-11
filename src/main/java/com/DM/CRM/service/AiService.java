package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.AiAskRequest;
import com.DM.CRM.dto.responseDto.AiAnswerResponse;
import com.DM.CRM.dto.responseDto.AiStatusResponse;

/**
 * Step 18: AI assistant on the Campaigns screen. Owner, Manager and Ads manager only.
 * The server reads the numbers, calculates the totals, builds the prompt and calls AiProvider.
 * The browser sends only the question and the filters, never numbers or a prompt.
 */
public interface AiService {

    /** Answers a question about the campaigns the caller may open. At most 50 questions per user per day. */
    AiAnswerResponse askAboutCampaigns(AiAskRequest request);

    /** Is real AI on, and how many questions are left today. */
    AiStatusResponse status();
}