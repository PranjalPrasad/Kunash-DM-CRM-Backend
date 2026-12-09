package com.DM.CRM.provider;

import com.DM.CRM.provider.dto.MetaAdAccountInfo;
import com.DM.CRM.provider.dto.MetaFormInfo;
import com.DM.CRM.provider.dto.MetaInsightRow;
import com.DM.CRM.provider.dto.MetaLeadData;
import com.DM.CRM.provider.dto.MetaPageInfo;
import com.DM.CRM.provider.dto.MetaTokenResult;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Everything the CRM needs from Meta (Facebook and Instagram). Services only talk to this interface.
 * app.provider.meta = mock (MockMetaProvider) or live (LiveMetaProvider).
 * Step 12 adds insights (daily metrics) to this interface.
 */
public interface MetaProvider {

    /** URL the browser opens to log in with Facebook. state comes from OAuthStateService. */
    String buildLoginUrl(String state);

    /** Swap the one-time code for an access token. */
    MetaTokenResult exchangeCode(String code);

    List<MetaAdAccountInfo> listAdAccounts(String accessToken);

    List<MetaPageInfo> listPages(String accessToken);

    List<MetaFormInfo> listForms(String accessToken, String pageId);

    /** Webhook only sends the lead id. This loads the answers. */
    MetaLeadData fetchLead(String accessToken, String leadId);

    /** A made-up lead for the "send test lead" button. Mock only; live providers use Meta's own test tool. */
    MetaLeadData buildTestLead(String pageId, String formId);

    /**
     * Creates the campaign on Meta (paused) and returns its Meta id. Step 12 calls this on the first publish;
     * setCampaignActive then switches it on.
     */
    String createCampaign(String accessToken, String adAccountExternalId, String name, String objective,
                          BigDecimal totalBudget, LocalDate startDate, LocalDate endDate);

    /** Daily numbers of one campaign from Meta Insights (used by the daily sync job, Step 18). */
    List<MetaInsightRow> fetchInsights(String accessToken, String externalCampaignId, LocalDate from, LocalDate to);

    /** Pause or resume one campaign on Meta. */
    void setCampaignActive(String accessToken, String externalCampaignId, boolean active);

    /** True when the X-Hub-Signature-256 header matches the raw body. */
    boolean verifySignature(String rawBody, String signatureHeader);

    /** Value Meta must receive when it verifies the webhook (hub.verify_token). */
    String webhookVerifyToken();

    /** Quick health check for the "Test" button. Throws when not usable. */
    void ping();
}
