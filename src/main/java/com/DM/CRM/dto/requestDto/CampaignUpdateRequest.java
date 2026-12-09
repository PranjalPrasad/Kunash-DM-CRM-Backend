package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.Platform;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Body of PUT /campaigns/{id}. Platform, budget, dates and ad account are the "terms" the client approved:
 * they can change in Draft, and after approval they send the campaign back for approval.
 * In Waiting, Active, Paused and Completed the terms cannot change. Name, objective, owner and notes always can.
 */
public record CampaignUpdateRequest(
        @NotBlank @Size(max = 150) String name,
        @NotNull Platform platform,
        @Size(max = 60) String objective,
        @NotNull @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal budget,
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        Long ownerUserId,
        Long adAccountId,
        @Size(max = 500) String notes) {
}
