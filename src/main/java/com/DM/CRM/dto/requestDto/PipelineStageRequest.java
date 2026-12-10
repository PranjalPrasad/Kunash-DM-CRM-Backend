package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.StageKind;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** One stage in PUT /leads/pipeline-config. id empty = new stage. The position in the list is the order. */
public record PipelineStageRequest(
        Long id,
        @NotBlank @Size(max = 60) String name,
        @NotNull StageKind kind,
        boolean active) {
}
