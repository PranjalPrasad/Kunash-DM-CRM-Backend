package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.Platform;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Body of POST /campaigns. budget is the total for the whole campaign in INR.
 * adAccountId is needed before a META campaign can be published. creativeIds are optional here
 * (they can also be set later with PUT /campaigns/{id}/creatives).
 */
public record CampaignRequest(
        @NotNull Long clientId,
        @NotBlank @Size(max = 150) String name,
        @NotNull Platform platform,
        @Size(max = 60) String objective,
        @NotNull @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal budget,
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        Long ownerUserId,
        Long adAccountId,
        @Size(max = 500) String notes,
        @Size(max = 30) List<Long> creativeIds) {
}
