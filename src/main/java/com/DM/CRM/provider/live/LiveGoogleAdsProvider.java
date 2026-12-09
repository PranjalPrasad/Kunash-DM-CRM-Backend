package com.DM.CRM.provider.live;

import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.GoogleAdsProvider;
import com.DM.CRM.provider.dto.GoogleAccountInfo;
import com.DM.CRM.provider.dto.GoogleTokenResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

/** Real Google Ads. Empty until Google gives the developer token. */
@Component
@ConditionalOnProperty(name = "app.provider.google", havingValue = "live")
public class LiveGoogleAdsProvider implements GoogleAdsProvider {

    @Override
    public String buildLoginUrl(String state) {
        throw new NotConfiguredException("LiveGoogleAdsProvider.buildLoginUrl is not finished yet");
    }

    @Override
    public GoogleTokenResult exchangeCode(String code) {
        throw new NotConfiguredException("LiveGoogleAdsProvider.exchangeCode is not finished yet");
    }

    @Override
    public List<GoogleAccountInfo> listAccounts(String accessToken) {
        throw new NotConfiguredException("LiveGoogleAdsProvider.listAccounts is not finished yet");
    }

    @Override
    public void ping() {
        throw new NotConfiguredException("Google Ads keys are missing (GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET, GOOGLE_DEV_TOKEN)");
    }
}
