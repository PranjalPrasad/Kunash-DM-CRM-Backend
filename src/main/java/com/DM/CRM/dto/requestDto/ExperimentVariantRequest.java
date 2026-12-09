package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** One side of a new experiment. creativeId is optional (the creative shown in this variant). */
public record ExperimentVariantRequest(
        @NotBlank @Size(max = 60) String label,
        Long creativeId) {
}
