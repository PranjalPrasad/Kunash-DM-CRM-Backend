package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.ExportRequestCreateRequest;
import com.DM.CRM.dto.responseDto.ExportDownloadResponse;
import com.DM.CRM.dto.responseDto.ExportRequestResponse;

import java.util.List;

/**
 * Step 17: "download all my client data". Owner only. The ZIP holds one CSV file per kind of record
 * (clients, products, campaigns, leads, invoices and so on). A link is emailed to the Owner; opening it needs sign-in.
 */
public interface ExportRequestService {

    /** Builds the ZIP now, saves it, emails the link. At most 5 requests per day. */
    ExportRequestResponse create(ExportRequestCreateRequest request);

    /** The last 20 requests of the signed-in Owner. */
    List<ExportRequestResponse> list();

    /** The ZIP of a ready request. Refused after it has expired. Every download is audited. */
    ExportDownloadResponse download(Long id);

    /**
     * For ExportCleanupJob (Step 18): deletes the files of expired requests and marks them Expired.
     * No sign-in or role check (the job has no user). Safe to run twice. Returns how many were cleaned.
     */
    int expireOld();
}
