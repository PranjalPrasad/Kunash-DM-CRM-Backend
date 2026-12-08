package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of PATCH /clients/{clientId}/media/move. Moves many files to one folder.
 * folderId null means "no folder".
 */
public record MediaMoveRequest(
        @NotEmpty @Size(max = 100) List<Long> ids,
        Long folderId) {
}