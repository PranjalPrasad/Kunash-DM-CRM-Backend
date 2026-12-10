package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.StageKind;

/** One pipeline stage in order. */
public record PipelineStageResponse(Long id, String name, int sortOrder, StageKind kind, String kindLabel, boolean active) {
}
