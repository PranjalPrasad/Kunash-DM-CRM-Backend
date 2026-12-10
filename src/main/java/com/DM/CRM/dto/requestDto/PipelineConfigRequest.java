package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of PUT /leads/pipeline-config. stages is the full list in order (2 to 12 stages).
 * rules may hold only the types you want to change.
 */
public record PipelineConfigRequest(
        @NotNull @Size(min = 2, max = 12) @Valid List<PipelineStageRequest> stages,
        @Valid List<ActivityRuleRequest> rules) {
}
