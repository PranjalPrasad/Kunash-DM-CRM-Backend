package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.EntityStatus;

public record CategoryResponse(
        Long id,
        Long clientId,
        Long parentId,
        String name,
        EntityStatus status) {
}
