package com.DM.CRM.dto.responseDto;

import org.springframework.core.io.Resource;

/**
 * What the controller needs to stream a file. This is not JSON, so it is never wrapped in ApiResponse.
 * inline true: the browser may show it in a tab (safe images, video, pdf). false: always a download.
 */
public record MediaDownloadResponse(
        Resource resource,
        String fileName,
        String contentType,
        boolean inline) {
}