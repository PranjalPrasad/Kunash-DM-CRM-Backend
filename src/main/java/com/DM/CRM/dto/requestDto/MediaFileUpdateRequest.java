package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Body of PATCH /media/{id}: rename, change folder, change tags.
 * folderId null means "no folder". tags is a comma separated text, like the Edit form on the Media screen.
 */
public record MediaFileUpdateRequest(
        @NotBlank @Size(max = 200) String name,
        Long folderId,
        @Size(max = 500) String tags) {
}
