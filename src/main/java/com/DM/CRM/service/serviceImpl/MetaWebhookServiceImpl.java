package com.DM.CRM.service.serviceImpl;

import com.DM.CRM.entity.MetaConnection;
import com.DM.CRM.entity.MetaFormLink;
import com.DM.CRM.entity.OAuthToken;
import com.DM.CRM.enums.IntegrationLogStatus;
import com.DM.CRM.enums.Platform;
import com.DM.CRM.event.MetaLeadReceivedEvent;
import com.DM.CRM.exception.ForbiddenException;
import com.DM.CRM.provider.MetaProvider;
import com.DM.CRM.provider.dto.MetaLeadData;
import com.DM.CRM.repository.MetaConnectionRepository;
import com.DM.CRM.repository.MetaFormLinkRepository;
import com.DM.CRM.repository.OAuthTokenRepository;
import com.DM.CRM.security.TokenCryptoService;
import com.DM.CRM.service.IntegrationLogService;
import com.DM.CRM.service.MetaWebhookService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Step 11: Meta lead-form webhook. No signed-in user: the signature check is the only door.
 * The JSON is read into plain Maps and Lists, so no Jackson tree classes are needed here.
 * Meta may send the same lead twice. The lead module (Step 13) must skip a repeated externalLeadId.
 */
@Service
@Transactional
public class MetaWebhookServiceImpl implements MetaWebhookService {

    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    private final MetaProvider metaProvider;
    private final MetaFormLinkRepository formLinkRepository;
    private final MetaConnectionRepository connectionRepository;
    private final OAuthTokenRepository tokenRepository;
    private final TokenCryptoService tokenCryptoService;
    private final IntegrationLogService logService;
    private final ApplicationEventPublisher eventPublisher;

    public MetaWebhookServiceImpl(MetaProvider metaProvider,
                                  MetaFormLinkRepository formLinkRepository,
                                  MetaConnectionRepository connectionRepository,
                                  OAuthTokenRepository tokenRepository,
                                  TokenCryptoService tokenCryptoService,
                                  IntegrationLogService logService,
                                  ApplicationEventPublisher eventPublisher) {
        this.metaProvider = metaProvider;
        this.formLinkRepository = formLinkRepository;
        this.connectionRepository = connectionRepository;
        this.tokenRepository = tokenRepository;
        this.tokenCryptoService = tokenCryptoService;
        this.logService = logService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public String verify(String mode, String verifyToken, String challenge) {
        String expected = metaProvider.webhookVerifyToken();
        boolean ok = "subscribe".equals(mode) && expected != null && !expected.isBlank() && verifyToken != null
                && MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), verifyToken.getBytes(StandardCharsets.UTF_8));
        if (!ok) {
            logService.record(null, Platform.META, "Webhook verify failed", IntegrationLogStatus.ERROR, "Wrong verify token");
            throw new ForbiddenException("Webhook verification failed");
        }
        logService.record(null, Platform.META, "Webhook verified", IntegrationLogStatus.SUCCESS, "Meta verified the webhook URL");
        return challenge;
    }

    @Override
    public void receive(String rawBody, String signatureHeader) {
        if (!metaProvider.verifySignature(rawBody, signatureHeader)) {
            logService.record(null, Platform.META, "Webhook rejected", IntegrationLogStatus.ERROR, "Signature does not match");
            throw new ForbiddenException("Invalid signature");
        }

        Map<?, ?> root;
        try {
            root = jsonMapper.readValue(rawBody, Map.class);
        } catch (Exception ex) {
            logService.record(null, Platform.META, "Webhook ignored", IntegrationLogStatus.WARNING, "Body is not valid JSON");
            return;
        }
        for (Object entry : asList(root.get("entry"))) {
            for (Object change : asList(asMap(entry).get("changes"))) {
                Map<?, ?> changeMap = asMap(change);
                if (!"leadgen".equals(text(changeMap.get("field")))) {
                    continue;
                }
                Map<?, ?> value = asMap(changeMap.get("value"));
                handleLead(text(value.get("page_id")), text(value.get("form_id")), text(value.get("leadgen_id")));
            }
        }
    }

    @Override
    public void ingest(MetaFormLink link, MetaLeadData lead, boolean test) {
        link.setLeadsCount(link.getLeadsCount() + 1);
        link.setLastLeadAt(Instant.now());
        formLinkRepository.save(link);

        String formName = link.getFormName() != null ? link.getFormName() : link.getFormId();
        logService.record(link.getClientId(), Platform.META, test ? "Test lead received" : "Lead received", IntegrationLogStatus.SUCCESS,
                "Lead " + lead.leadId() + " from form " + formName);
        eventPublisher.publishEvent(new MetaLeadReceivedEvent(link.getClientId(), link.getId(), link.getCampaignId(),
                link.getOwnerUserId(), lead.leadId(), formName, lead.createdAt(), lead.fields(), test));
    }

    // ------------------------------------------------------------------ helpers

    /** One bad lead must not stop the others, and Meta must still get a 200 so it does not retry forever. */
    private void handleLead(String pageId, String formId, String leadId) {
        Long clientId = null;
        try {
            Optional<MetaFormLink> found = formId == null ? Optional.empty() : formLinkRepository.findFirstByFormIdAndActiveTrueOrderByIdDesc(formId);
            if (found.isEmpty() || leadId == null) {
                logService.record(null, Platform.META, "Lead ignored", IntegrationLogStatus.WARNING,
                        "No active form link for form " + formId + " (page " + pageId + ")");
                return;
            }
            MetaFormLink link = found.get();
            clientId = link.getClientId();
            MetaConnection connection = connectionRepository.findById(link.getConnectionId()).orElse(null);
            OAuthToken token = connection == null ? null : tokenRepository.findById(connection.getOauthTokenId()).orElse(null);
            if (token == null) {
                logService.record(clientId, Platform.META, "Lead failed", IntegrationLogStatus.ERROR, "The Meta login is missing. Reconnect the page.");
                return;
            }
            MetaLeadData lead = metaProvider.fetchLead(tokenCryptoService.decrypt(token.getAccessTokenEnc()), leadId);
            ingest(link, lead, false);
        } catch (RuntimeException ex) {
            logService.record(clientId, Platform.META, "Lead failed", IntegrationLogStatus.ERROR, ex.getMessage());
        }
    }

    private static Map<?, ?> asMap(Object value) {
        return value instanceof Map<?, ?> map ? map : Map.of();
    }

    private static List<?> asList(Object value) {
        return value instanceof List<?> list ? list : List.of();
    }

    /** Ids can arrive as text or as numbers. */
    private static String text(Object value) {
        return value == null ? null : String.valueOf(value);
    }
}
