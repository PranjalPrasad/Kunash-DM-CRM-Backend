package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** One monthly add-on of a client plan, for example 2 x "Extra creative pack". */
public record ClientPlanAddonRequest(
        @NotNull Long addonId,
        @Min(1) @Max(100) int quantity) {
}
