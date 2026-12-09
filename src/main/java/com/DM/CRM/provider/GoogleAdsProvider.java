package com.DM.CRM.provider;

import com.DM.CRM.provider.dto.GoogleAccountInfo;
import com.DM.CRM.provider.dto.GoogleTokenResult;

import java.util.List;

/**
 * Google login and Google Ads accounts. app.provider.google = mock or live.
 * Metrics and pause/resume come in Step 12.
 */
public interface GoogleAdsProvider {

    String buildLoginUrl(String state);

    GoogleTokenResult exchangeCode(String code);

    List<GoogleAccountInfo> listAccounts(String accessToken);

    void ping();
}
