package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.CreativeFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of POST /creatives. The files are chosen from the Media library (mediaFileIds).
 * Image and Video need exactly 1 file of that type. Carousel needs 2 to 10 images.
 * submit = true sends it for client approval at once (files are then required).
 */
public record CreativeRequest(
        @NotNull Long clientId,
        Long productId,
        Long campaignId,
        @NotBlank @Size(max = 150) String title,
        @NotNull CreativeFormat format,
        @Size(max = 200) String offer,
        @Size(max = 500) String caption,
        @Size(max = 500) @Pattern(regexp = "^$|^https?://\\S+$", message = "must start with http:// or https://") String link,
        @Size(max = 10) List<Long> mediaFileIds,
        boolean submit) {
}