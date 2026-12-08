package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Create or update a category. parentId = null for a top-level category.
 */
public record CategoryRequest(
        @NotBlank @Size(max = 100) String name,
        Long parentId) {
}
