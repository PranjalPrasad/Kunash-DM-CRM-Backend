package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.SettingsUpdateRequest;
import com.DM.CRM.dto.responseDto.PublicSettingsResponse;
import com.DM.CRM.dto.responseDto.SettingSectionResponse;
import com.DM.CRM.dto.responseDto.SettingsResponse;

/**
 * Step 17: agency settings. Owner only (except publicSettings). Every change is validated again on the server
 * and written to the audit log (category Settings).
 */
public interface SettingsService {

    SettingsResponse getAll();

    /** section is the URL word: profile, branding, invoicing, whatsapp or security. Only the sent keys change. */
    SettingSectionResponse update(String section, SettingsUpdateRequest request);

    /** Branding for the top bar and login screen. Any signed-in user. */
    PublicSettingsResponse publicSettings();
}
