package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreativeCommentRequest(@NotBlank @Size(max = 1000) String text) {
}