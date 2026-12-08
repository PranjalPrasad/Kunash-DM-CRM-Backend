package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Body of PUT /creatives/{id}: the "Edit details" form. Format and files change only through a new version.
 * If the creative was Approved and the offer, caption or link changes, it goes back to Waiting for approval.
 */
public record CreativeUpdateRequest(
        @NotBlank @Size(max = 150) String title,
        Long productId,
        Long campaignId,
        @Size(max = 200) String offer,
        @Size(max = 500) String caption,
        @Size(max = 500) @Pattern(regexp = "^$|^https?://\\S+$", message = "must start with http:// or https://") String link) {
}