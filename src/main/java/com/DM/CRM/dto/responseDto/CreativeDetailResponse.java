package com.DM.CRM.dto.responseDto;

import java.util.List;

/**
 * Creative plus all its versions (newest first), for the detail panel.
 */
public record CreativeDetailResponse(
        CreativeResponse creative,
        List<CreativeVersionResponse> versions) {
}