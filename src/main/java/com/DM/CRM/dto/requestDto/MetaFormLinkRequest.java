package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Link one Meta lead form to a campaign and to the staff user who follows up its leads.
 * campaignId is optional (campaigns are checked from Step 12).
 */
public record MetaFormLinkRequest(
        @NotNull Long connectionId,
        @NotBlank @Size(max = 60) String formId,
        @Size(max = 150) String formName,
        Long campaignId,
        @NotNull Long ownerUserId) {
}
