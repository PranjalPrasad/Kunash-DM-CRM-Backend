package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/** Body of PUT /experiments/{id}/stats. */
public record ExperimentStatsRequest(@NotEmpty @Valid List<ExperimentVariantStatsRequest> variants) {
}
