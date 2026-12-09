package com.DM.CRM.provider.mock;

import com.DM.CRM.config.GoogleProperties;
import com.DM.CRM.provider.GoogleAdsProvider;
import com.DM.CRM.provider.dto.GoogleAccountInfo;
import com.DM.CRM.provider.dto.GoogleTokenResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Component
@ConditionalOnProperty(name = "app.provider.google", havingValue = "mock", matchIfMissing = true)
public class MockGoogleAdsProvider implements GoogleAdsProvider {

    private static final String MOCK_CODE = "MOCK_CODE";

    private final GoogleProperties properties;

    public MockGoogleAdsProvider(GoogleProperties properties) {
        this.properties = properties;
    }

    @Override
    public String buildLoginUrl(String state) {
        return properties.redirectUrl() + "?code=" + MOCK_CODE + "&state=" + state;
    }

    @Override
    public GoogleTokenResult exchangeCode(String code) {
        if (!MOCK_CODE.equals(code)) {
            throw new IllegalArgumentException("Mock Google accepts only code " + MOCK_CODE);
        }
        return new GoogleTokenResult("mock-google-access-" + UUID.randomUUID(), "mock-google-refresh-" + UUID.randomUUID(),
                Instant.now().plus(1, ChronoUnit.HOURS), "mock.user@example.com");
    }

    @Override
    public List<GoogleAccountInfo> listAccounts(String accessToken) {
        return List.of(new GoogleAccountInfo("123-456-7890", "Mock Google Ads Account", "INR"));
    }

    @Override
    public void ping() {
        // always fine
    }
}
