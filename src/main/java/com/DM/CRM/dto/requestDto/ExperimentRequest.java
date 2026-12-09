package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of POST /campaigns/{id}/experiments. variable is what is tested (creative, copy, audience, offer...).
 * Two to four variants, each with its own label.
 */
public record ExperimentRequest(
        @NotBlank @Size(max = 150) String name,
        @Size(max = 500) String hypothesis,
        @Size(max = 100) String variable,
        @NotNull @Size(min = 2, max = 4) @Valid List<ExperimentVariantRequest> variants) {
}
