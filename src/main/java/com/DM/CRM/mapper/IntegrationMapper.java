package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.AdAccountResponse;
import com.DM.CRM.dto.responseDto.IntegrationLogResponse;
import com.DM.CRM.dto.responseDto.MetaConnectionResponse;
import com.DM.CRM.dto.responseDto.MetaFormLinkResponse;
import com.DM.CRM.entity.AdAccount;
import com.DM.CRM.entity.IntegrationLog;
import com.DM.CRM.entity.MetaConnection;
import com.DM.CRM.entity.MetaFormLink;
import com.DM.CRM.entity.OAuthToken;
import com.DM.CRM.enums.IntegrationStatus;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Entity to response, written by hand. Tokens are never mapped: only their expiry date leaves the server.
 */
@Component
public class IntegrationMapper {

    private static final int EXPIRING_DAYS = 7;

    /**
     * The status the screen shows. A DISCONNECTED row stays disconnected. Otherwise the token's end date wins:
     * already over = EXPIRED, ends within 7 days = EXPIRING. So the screen is right even before TokenExpiryJob runs.
     */
    public IntegrationStatus effectiveStatus(IntegrationStatus stored, OAuthToken token) {
        if (stored == IntegrationStatus.DISCONNECTED || token == null || token.getExpiresAt() == null) {
            return stored;
        }
        Instant now = Instant.now();
        if (token.getExpiresAt().isBefore(now)) {
            return IntegrationStatus.EXPIRED;
        }
        if (token.getExpiresAt().isBefore(now.plus(EXPIRING_DAYS, ChronoUnit.DAYS))) {
            return IntegrationStatus.EXPIRING;
        }
        return stored;
    }

    public MetaConnectionResponse toConnectionResponse(MetaConnection c, OAuthToken token, AdAccount adAccount, int formLinkCount) {
        IntegrationStatus status = effectiveStatus(c.getStatus(), token);
        return new MetaConnectionResponse(
                c.getId(),
                c.getClientId(),
                c.getPageId(),
                c.getPageName(),
                adAccount == null ? null : adAccount.getId(),
                adAccount == null ? null : adAccount.getName(),
                adAccount == null ? null : adAccount.getExternalId(),
                status,
                status.getLabel(),
                token == null ? null : token.getExpiresAt(),
                formLinkCount,
                c.getCreatedAt());
    }

    public MetaFormLinkResponse toFormLinkResponse(MetaFormLink l, String pageName, String ownerName) {
        return new MetaFormLinkResponse(
                l.getId(),
                l.getClientId(),
                l.getConnectionId(),
                pageName,
                l.getFormId(),
                l.getFormName(),
                l.getCampaignId(),
                l.getOwnerUserId(),
                ownerName,
                l.isActive(),
                l.getLeadsCount(),
                l.getLastLeadAt());
    }

    public AdAccountResponse toAdAccountResponse(AdAccount a, OAuthToken token) {
        IntegrationStatus status = effectiveStatus(a.getStatus(), token);
        return new AdAccountResponse(
                a.getId(),
                a.getClientId(),
                a.getPlatform(),
                a.getPlatform().getLabel(),
                a.getExternalId(),
                a.getName(),
                a.getCurrency(),
                status,
                status.getLabel(),
                a.getLastSyncAt());
    }

    public IntegrationLogResponse toLogResponse(IntegrationLog l) {
        return new IntegrationLogResponse(
                l.getId(),
                l.getClientId(),
                l.getPlatform(),
                l.getEvent(),
                l.getStatus(),
                l.getStatus().getLabel(),
                l.getMessage(),
                l.getCreatedAt());
    }
}
