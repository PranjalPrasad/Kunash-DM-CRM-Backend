package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotNull;

/**
 * Body of PATCH /communications/{id}: mark a commitment done (true) or open again (false).
 */
public record CommunicationDoneRequest(@NotNull Boolean done) {
}
