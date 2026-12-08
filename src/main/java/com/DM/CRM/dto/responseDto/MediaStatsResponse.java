package com.DM.CRM.dto.responseDto;

/**
 * Numbers for the four cards on top of the Media screen.
 */
public record MediaStatsResponse(
        long totalFiles,
        long images,
        long videos,
        long documents,
        long storageUsedBytes,
        long storageLimitBytes) {
}