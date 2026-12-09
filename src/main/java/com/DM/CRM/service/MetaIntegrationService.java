package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.MetaFormLinkPatchRequest;
import com.DM.CRM.dto.requestDto.MetaFormLinkRequest;
import com.DM.CRM.dto.responseDto.IntegrationLogResponse;
import com.DM.CRM.dto.responseDto.MetaConnectionResponse;
import com.DM.CRM.dto.responseDto.MetaFormLinkResponse;
import com.DM.CRM.dto.responseDto.MetaFormLinkStatusResponse;
import com.DM.CRM.dto.responseDto.MetaFormResponse;
import com.DM.CRM.dto.responseDto.MetaStatsResponse;
import com.DM.CRM.dto.responseDto.OAuthStartResponse;
import com.DM.CRM.dto.responseDto.PageResponse;

import java.util.List;

/** Routes of meta-api.js. Staff roles OWNER, MANAGER and ADS_MANAGER only (except completeConnect, the public callback). */
public interface MetaIntegrationService {

    List<MetaConnectionResponse> connections(Long clientId);

    OAuthStartResponse startConnect(Long clientId);

    /** Public callback after the Meta login. Always returns the page to send the browser to (never throws for a bad login). */
    String completeConnect(String code, String state, String error);

    void disconnect(Long connectionId);

    List<MetaFormResponse> forms(Long connectionId);

    List<MetaFormLinkResponse> formLinks(Long clientId);

    MetaFormLinkResponse linkForm(MetaFormLinkRequest request);

    MetaFormLinkResponse updateFormLink(Long id, MetaFormLinkPatchRequest request);

    void unlinkForm(Long id);

    MetaFormLinkStatusResponse formLinkStatus(Long id);

    /** Mock mode: sends a made-up lead through the same path a real webhook lead takes. */
    MetaFormLinkResponse sendTestLead(Long id);

    PageResponse<IntegrationLogResponse> log(Long clientId, int page, int size);

    MetaStatsResponse stats(Long clientId);
}
