package com.DM.CRM.provider.mock;

import com.DM.CRM.config.MetaProperties;
import com.DM.CRM.provider.MetaProvider;
import com.DM.CRM.provider.dto.MetaAdAccountInfo;
import com.DM.CRM.provider.dto.MetaFormInfo;
import com.DM.CRM.provider.dto.MetaInsightRow;
import com.DM.CRM.provider.dto.MetaLeadData;
import com.DM.CRM.provider.dto.MetaPageInfo;
import com.DM.CRM.provider.dto.MetaTokenResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/**
 * Fake Meta. Needs no keys. The "login" simply sends the browser straight back to our own callback
 * with code=MOCK_CODE, so the full connect flow can be tested in Postman and in the browser.
 * Same idea as MODE: 'mock' in meta-api.js.
 */
@Component
@ConditionalOnProperty(name = "app.provider.meta", havingValue = "mock", matchIfMissing = true)
public class MockMetaProvider implements MetaProvider {

    private static final String MOCK_CODE = "MOCK_CODE";

    private final MetaProperties properties;

    public MockMetaProvider(MetaProperties properties) {
        this.properties = properties;
    }

    @Override
    public String buildLoginUrl(String state) {
        return properties.redirectUrl() + "?code=" + MOCK_CODE + "&state=" + state;
    }

    @Override
    public MetaTokenResult exchangeCode(String code) {
        if (!MOCK_CODE.equals(code)) {
            throw new IllegalArgumentException("Mock Meta accepts only code " + MOCK_CODE);
        }
        return new MetaTokenResult("mock-access-" + UUID.randomUUID(), Instant.now().plus(60, ChronoUnit.DAYS),
                "Mock Meta User", "ads_management,ads_read,leads_retrieval,pages_show_list");
    }

    @Override
    public List<MetaAdAccountInfo> listAdAccounts(String accessToken) {
        return List.of(new MetaAdAccountInfo("act_1000000001", "Mock Ad Account", "INR"));
    }

    @Override
    public List<MetaPageInfo> listPages(String accessToken) {
        return List.of(new MetaPageInfo("mock_page_1001", "Mock Business Page"),
                new MetaPageInfo("mock_page_1002", "Mock Offers Page"));
    }

    @Override
    public List<MetaFormInfo> listForms(String accessToken, String pageId) {
        return List.of(new MetaFormInfo(pageId + "_form_1", "Diwali Sale Enquiry", "ACTIVE"),
                new MetaFormInfo(pageId + "_form_2", "Free Consultation", "ACTIVE"),
                new MetaFormInfo(pageId + "_form_3", "Old Form (archived)", "ARCHIVED"));
    }

    @Override
    public MetaLeadData fetchLead(String accessToken, String leadId) {
        return buildTestLead("mock_page_1001", "mock_page_1001_form_1");
    }

    @Override
    public MetaLeadData buildTestLead(String pageId, String formId) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("full_name", "Test Lead " + (int) (Math.random() * 900 + 100));
        fields.put("phone_number", "+9198765" + (int) (Math.random() * 90000 + 10000));
        fields.put("email", "test.lead@example.com");
        fields.put("city", "Pune");
        return new MetaLeadData("mock_lead_" + UUID.randomUUID(), formId, pageId, Instant.now(), fields);
    }

    @Override
    public String createCampaign(String accessToken, String adAccountExternalId, String name, String objective,
                                 BigDecimal totalBudget, LocalDate startDate, LocalDate endDate) {
        return "mock_cmp_" + UUID.randomUUID();
    }

    /** Made-up but repeatable numbers: the same campaign and day always give the same row. At most 92 days. */
    @Override
    public List<MetaInsightRow> fetchInsights(String accessToken, String externalCampaignId, LocalDate from, LocalDate to) {
        List<MetaInsightRow> rows = new ArrayList<>();
        LocalDate day = from;
        int count = 0;
        while (!day.isAfter(to) && count < 92) {
            Random random = new Random(externalCampaignId.hashCode() * 31L + day.toEpochDay());
            long impressions = 8000 + random.nextInt(22000);
            long clicks = Math.max(1, impressions * (8 + random.nextInt(25)) / 1000);
            long reach = impressions * 70 / 100;
            long leads = clicks * (3 + random.nextInt(8)) / 100;
            BigDecimal spend = BigDecimal.valueOf(500 + random.nextInt(2000)).setScale(2);
            rows.add(new MetaInsightRow(day, spend, impressions, reach, clicks, leads));
            day = day.plusDays(1);
            count++;
        }
        return rows;
    }

    @Override
    public void setCampaignActive(String accessToken, String externalCampaignId, boolean active) {
        // nothing to do in mock mode
    }

    /** Mock mode has no app secret, so every signature is accepted. Never use mock mode in production. */
    @Override
    public boolean verifySignature(String rawBody, String signatureHeader) {
        return true;
    }

    @Override
    public String webhookVerifyToken() {
        return properties.verifyToken();
    }

    @Override
    public void ping() {
        // always fine
    }
}
