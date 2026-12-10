package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.StageKind;

/** Number of leads in one stage. */
public record LeadStageCountResponse(Long stageId, String stageName, StageKind kind, long count) {
}
