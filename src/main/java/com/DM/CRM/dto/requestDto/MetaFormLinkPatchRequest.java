package com.DM.CRM.dto.requestDto;

/** Any field left out (null) stays as it is. */
public record MetaFormLinkPatchRequest(Long campaignId, Long ownerUserId, Boolean active) {
}
