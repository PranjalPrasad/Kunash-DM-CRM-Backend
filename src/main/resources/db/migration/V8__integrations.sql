-- V8: ad accounts, OAuth tokens, Meta connections, lead-form links, integration log, OAuth state.
-- Tokens are stored ENCRYPTED (AES-GCM, TokenCryptoService). The browser never sees them.
-- meta_form_links.campaign_id has no foreign key because campaigns come in V9.

CREATE TABLE oauth_tokens (
    id                 BIGINT       NOT NULL AUTO_INCREMENT,
    client_id          BIGINT       NOT NULL,
    platform           VARCHAR(20)  NOT NULL,
    external_user_name VARCHAR(150) NULL,
    access_token_enc   TEXT         NOT NULL,
    refresh_token_enc  TEXT         NULL,
    scopes             VARCHAR(500) NULL,
    expires_at         DATETIME(6)  NULL,
    status             VARCHAR(20)  NOT NULL,
    connected_by       BIGINT       NULL,
    created_at         DATETIME(6)  NOT NULL,
    updated_at         DATETIME(6)  NOT NULL,
    created_by         BIGINT       NULL,
    updated_by         BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_oauth_tokens_client (client_id, platform),
    INDEX idx_oauth_tokens_expiry (status, expires_at),
    CONSTRAINT fk_oauth_tokens_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE ad_accounts (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    client_id      BIGINT       NOT NULL,
    platform       VARCHAR(20)  NOT NULL,
    external_id    VARCHAR(60)  NOT NULL,
    name           VARCHAR(150) NOT NULL,
    currency       VARCHAR(10)  NULL,
    status         VARCHAR(20)  NOT NULL,
    oauth_token_id BIGINT       NULL,
    last_sync_at   DATETIME(6)  NULL,
    created_at     DATETIME(6)  NOT NULL,
    updated_at     DATETIME(6)  NOT NULL,
    created_by     BIGINT       NULL,
    updated_by     BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_ad_accounts UNIQUE (client_id, platform, external_id),
    INDEX idx_ad_accounts_client (client_id),
    CONSTRAINT fk_ad_accounts_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_ad_accounts_token FOREIGN KEY (oauth_token_id) REFERENCES oauth_tokens (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE meta_connections (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    client_id      BIGINT       NOT NULL,
    oauth_token_id BIGINT       NOT NULL,
    ad_account_id  BIGINT       NULL,
    page_id        VARCHAR(60)  NOT NULL,
    page_name      VARCHAR(150) NOT NULL,
    status         VARCHAR(20)  NOT NULL,
    created_at     DATETIME(6)  NOT NULL,
    updated_at     DATETIME(6)  NOT NULL,
    created_by     BIGINT       NULL,
    updated_by     BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_meta_connections UNIQUE (client_id, page_id),
    INDEX idx_meta_connections_page (page_id),
    CONSTRAINT fk_meta_conn_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_meta_conn_token FOREIGN KEY (oauth_token_id) REFERENCES oauth_tokens (id),
    CONSTRAINT fk_meta_conn_adacc FOREIGN KEY (ad_account_id) REFERENCES ad_accounts (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE meta_form_links (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    client_id     BIGINT       NOT NULL,
    connection_id BIGINT       NOT NULL,
    form_id       VARCHAR(60)  NOT NULL,
    form_name     VARCHAR(150) NULL,
    campaign_id   BIGINT       NULL,
    owner_user_id BIGINT       NOT NULL COMMENT 'Staff user who gets the new lead',
    active        TINYINT(1)   NOT NULL DEFAULT 1,
    leads_count   INT          NOT NULL DEFAULT 0,
    last_lead_at  DATETIME(6)  NULL,
    created_at    DATETIME(6)  NOT NULL,
    updated_at    DATETIME(6)  NOT NULL,
    created_by    BIGINT       NULL,
    updated_by    BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_meta_form_links UNIQUE (connection_id, form_id),
    INDEX idx_meta_form_links_form (form_id, active),
    INDEX idx_meta_form_links_client (client_id),
    CONSTRAINT fk_mfl_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_mfl_conn FOREIGN KEY (connection_id) REFERENCES meta_connections (id) ON DELETE CASCADE,
    CONSTRAINT fk_mfl_owner FOREIGN KEY (owner_user_id) REFERENCES users (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- Append-only: the app only inserts.
CREATE TABLE integration_logs (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    client_id  BIGINT       NULL,
    platform   VARCHAR(20)  NOT NULL,
    event      VARCHAR(60)  NOT NULL,
    status     VARCHAR(20)  NOT NULL,
    message    VARCHAR(500) NULL,
    created_at DATETIME(6)  NOT NULL,
    updated_at DATETIME(6)  NOT NULL,
    created_by BIGINT       NULL,
    updated_by BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_integration_logs_client (client_id, id),
    INDEX idx_integration_logs_platform (platform, id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- One-time random value that stops fake OAuth callbacks. Valid 10 minutes, used once.
CREATE TABLE oauth_states (
    id         BIGINT      NOT NULL AUTO_INCREMENT,
    state      VARCHAR(80) NOT NULL,
    client_id  BIGINT      NOT NULL,
    user_id    BIGINT      NOT NULL,
    platform   VARCHAR(20) NOT NULL,
    expires_at DATETIME(6) NOT NULL,
    used       TINYINT(1)  NOT NULL DEFAULT 0,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    created_by BIGINT      NULL,
    updated_by BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_oauth_states UNIQUE (state)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
