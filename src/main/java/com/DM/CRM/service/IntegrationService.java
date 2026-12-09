package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.AdAccountResponse;
import com.DM.CRM.dto.responseDto.OAuthStartResponse;
import com.DM.CRM.dto.responseDto.ServiceStatusResponse;
import com.DM.CRM.dto.responseDto.ServiceTestResponse;

import java.util.List;

/** Services list, test button and Google login. OWNER and MANAGER (Google connect also ADS_MANAGER). */
public interface IntegrationService {

    List<ServiceStatusResponse> services();

    ServiceTestResponse test(String key);

    OAuthStartResponse startGoogle(Long clientId);

    /** Public callback. Returns the page to send the browser to. */
    String completeGoogle(String code, String state, String error);

    List<AdAccountResponse> googleAccounts(Long clientId);
}
