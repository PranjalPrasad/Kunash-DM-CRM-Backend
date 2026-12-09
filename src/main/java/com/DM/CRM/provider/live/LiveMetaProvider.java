package com.DM.CRM.provider.live;

import com.DM.CRM.config.MetaProperties;
import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.MetaProvider;
import com.DM.CRM.provider.dto.MetaAdAccountInfo;
import com.DM.CRM.provider.dto.MetaFormInfo;
import com.DM.CRM.provider.dto.MetaInsightRow;
import com.DM.CRM.provider.dto.MetaLeadData;
import com.DM.CRM.provider.dto.MetaPageInfo;
import com.DM.CRM.provider.dto.MetaTokenResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HexFormat;
import java.util.List;

/**
 * Real Meta. Login URL and webhook signature check are finished (they need no HTTP call).
 * Every other method throws NotConfiguredException: fill the HTTP call when Meta app review is approved
 * and META_APP_ID / META_APP_SECRET / META_VERIFY_TOKEN are set on the server.
 * Controllers, tables, token storage, webhooks and logging already work with this class.
 */
@Component
@ConditionalOnProperty(name = "app.provider.meta", havingValue = "live")
public class LiveMetaProvider implements MetaProvider {

    private final MetaProperties properties;

    public LiveMetaProvider(MetaProperties properties) {
        this.properties = properties;
    }

    @Override
    public String buildLoginUrl(String state) {
        requireKeys();
        return "https://www.facebook.com/" + properties.graphVersion() + "/dialog/oauth"
                + "?client_id=" + enc(properties.appId())
                + "&redirect_uri=" + enc(properties.redirectUrl())
                + "&state=" + enc(state)
                + "&scope=" + enc(properties.scopes());
    }

    @Override
    public MetaTokenResult exchangeCode(String code) {
        // TODO: GET /oauth/access_token (code), then exchange for a long-lived token.
        throw notFinished("exchangeCode");
    }

    @Override
    public List<MetaAdAccountInfo> listAdAccounts(String accessToken) {
        // TODO: GET /me/adaccounts
        throw notFinished("listAdAccounts");
    }

    @Override
    public List<MetaPageInfo> listPages(String accessToken) {
        // TODO: GET /me/accounts
        throw notFinished("listPages");
    }

    @Override
    public List<MetaFormInfo> listForms(String accessToken, String pageId) {
        // TODO: GET /{page-id}/leadgen_forms (needs the page access token)
        throw notFinished("listForms");
    }

    @Override
    public MetaLeadData fetchLead(String accessToken, String leadId) {
        // TODO: GET /{leadgen-id}
        throw notFinished("fetchLead");
    }

    @Override
    public MetaLeadData buildTestLead(String pageId, String formId) {
        throw new NotConfiguredException("Test leads are available in mock mode only. Use Meta's Lead Ads Testing Tool in live mode.");
    }

    @Override
    public String createCampaign(String accessToken, String adAccountExternalId, String name, String objective,
                                 BigDecimal totalBudget, LocalDate startDate, LocalDate endDate) {
        // TODO: POST /{ad-account-id}/campaigns with name, objective, status=PAUSED; return the new id
        throw notFinished("createCampaign");
    }

    @Override
    public List<MetaInsightRow> fetchInsights(String accessToken, String externalCampaignId, LocalDate from, LocalDate to) {
        // TODO: GET /{campaign-id}/insights?time_increment=1&time_range=... (spend, impressions, reach, clicks, actions[lead])
        throw notFinished("fetchInsights");
    }

    @Override
    public void setCampaignActive(String accessToken, String externalCampaignId, boolean active) {
        // TODO: POST /{campaign-id} status=ACTIVE or PAUSED
        throw notFinished("setCampaignActive");
    }

    @Override
    public boolean verifySignature(String rawBody, String signatureHeader) {
        if (properties.appSecret() == null || properties.appSecret().isBlank()
                || signatureHeader == null || !signatureHeader.startsWith("sha256=")) {
            return false;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(properties.appSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] expected = mac.doFinal(rawBody.getBytes(StandardCharsets.UTF_8));
            byte[] received = HexFormat.of().parseHex(signatureHeader.substring("sha256=".length()));
            return MessageDigest.isEqual(expected, received);
        } catch (GeneralSecurityException | IllegalArgumentException ex) {
            return false;
        }
    }

    @Override
    public String webhookVerifyToken() {
        return properties.verifyToken();
    }

    @Override
    public void ping() {
        requireKeys();
    }

    private void requireKeys() {
        if (isBlank(properties.appId()) || isBlank(properties.appSecret()) || isBlank(properties.verifyToken())) {
            throw new NotConfiguredException("Meta keys are missing. Set META_APP_ID, META_APP_SECRET and META_VERIFY_TOKEN.");
        }
    }

    private static NotConfiguredException notFinished(String method) {
        return new NotConfiguredException("LiveMetaProvider." + method + " is not finished yet");
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private static String enc(String value) {
        return URLEncoder.encode(value == null ? "" : value, StandardCharsets.UTF_8);
    }
}
