package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of PUT /campaigns/{id}/creatives. This is the full new list (it replaces the old one).
 * In Draft any creative of the client can be chosen. After Draft every chosen creative must be Approved.
 */
public record CampaignCreativesRequest(@NotNull @Size(max = 30) List<Long> creativeIds) {
}
