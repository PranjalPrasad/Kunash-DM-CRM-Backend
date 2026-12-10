package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.LeadImportResponse;
import org.springframework.web.multipart.MultipartFile;

/** Step 13: CSV import (Meta's own export works: UTF-16 or UTF-8, tab, comma or semicolon). */
public interface LeadImportService {

    LeadImportResponse importCsv(Long clientId, Long campaignId, Long ownerUserId, MultipartFile file);
}
