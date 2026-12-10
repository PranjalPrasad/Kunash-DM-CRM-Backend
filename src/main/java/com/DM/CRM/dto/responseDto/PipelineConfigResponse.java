package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Answer of GET and PUT /leads/pipeline-config. */
public record PipelineConfigResponse(List<PipelineStageResponse> stages, List<ActivityRuleResponse> rules) {
}
