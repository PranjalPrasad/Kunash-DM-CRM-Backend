package com.DM.CRM.dto.requestDto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * The full list of clients an agency staff user may open. Replaces the old list. Empty list = no clients.
 */
public record UserClientAccessRequest(@NotNull @Size(max = 500) List<Long> clientIds) {
}
