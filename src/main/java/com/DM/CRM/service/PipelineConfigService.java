package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.PipelineConfigRequest;
import com.DM.CRM.dto.responseDto.PipelineConfigResponse;

/** Step 13: the lead pipeline stages and follow-up rules, shared by the whole agency. */
public interface PipelineConfigService {

    PipelineConfigResponse get();

    /** Owner and Manager only. Replaces the stage list. A stage that still has leads cannot be removed. */
    PipelineConfigResponse update(PipelineConfigRequest request);
}
