package com.DM.CRM.dto.responseDto;

import org.springframework.core.io.Resource;

/** The stored ZIP and the file name to download it with. */
public record ExportDownloadResponse(String fileName, Resource resource) {
}
