package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Body of POST /clients/{clientId}/media-folders and PUT /media-folders/{id}.
 */
public record MediaFolderRequest(@NotBlank @Size(max = 100) String name) {
}
