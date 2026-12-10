package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.LeadExportResponse;
import com.DM.CRM.enums.LeadSource;

/** Step 13: CSV export of the leads the caller may open, with the same filters as the list. */
public interface LeadExportService {

    LeadExportResponse export(Long clientId, Long campaignId, Long stageId, Long ownerUserId, LeadSource source,
                              boolean dueOnly, String q);
}
