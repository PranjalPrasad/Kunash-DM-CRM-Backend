package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of POST /creatives/{id}/versions: the "Upload new version" form.
 * offer, caption and link left out (null) keep the current text. The new version goes straight to approval.
 */
public record CreativeVersionRequest(
        @Size(max = 300) String note,
        @Size(max = 200) String offer,
        @Size(max = 500) String caption,
        @Size(max = 500) @Pattern(regexp = "^$|^https?://\\S+$", message = "must start with http:// or https://") String link,
        @NotEmpty @Size(max = 10) List<Long> mediaFileIds) {
}