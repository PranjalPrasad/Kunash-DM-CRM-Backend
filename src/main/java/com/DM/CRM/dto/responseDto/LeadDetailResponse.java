package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Answer of GET /leads/{id}. activities are agency-internal, so client users get an empty list. */
public record LeadDetailResponse(LeadResponse lead, List<LeadActivityResponse> activities) {
}
