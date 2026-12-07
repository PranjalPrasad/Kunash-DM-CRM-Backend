package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Which clients a staff user may open. */
public record UserClientAccessResponse(Long userId, List<Long> clientIds) {
}
