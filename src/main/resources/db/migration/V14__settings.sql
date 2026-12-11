-- V14: agency settings, notification channel table, data export requests (Step 17).
-- settings: one row per changed value (section + key). A key with no row uses the default from application properties,
--   so the app works on a fresh database and "reset to default" is just deleting the row. Secrets are NEVER stored here (they stay in environment variables).
-- notification_prefs: which channels (in-app, email, WhatsApp) are on for each event. One row per NotificationType.
-- export_requests: the Owner's "download all client data" requests. The ZIP lives in file storage, only its key is kept here.

CREATE TABLE settings (
    id            BIGINT        NOT NULL AUTO_INCREMENT,
    section       VARCHAR(30)   NOT NULL,
    setting_key   VARCHAR(60)   NOT NULL,
    setting_value VARCHAR(1000) NOT NULL,
    created_at    DATETIME(6)   NOT NULL,
    updated_at    DATETIME(6)   NOT NULL,
    created_by    BIGINT        NULL,
    updated_by    BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_settings_key UNIQUE (section, setting_key)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE notification_prefs (
    id         BIGINT      NOT NULL AUTO_INCREMENT,
    type       VARCHAR(30) NOT NULL,
    in_app     BOOLEAN     NOT NULL DEFAULT TRUE,
    email      BOOLEAN     NOT NULL DEFAULT FALSE,
    whatsapp   BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    created_by BIGINT      NULL,
    updated_by BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_notification_prefs_type UNIQUE (type)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

INSERT INTO notification_prefs (type, in_app, email, whatsapp, created_at, updated_at) VALUES
    ('APPROVAL', TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('RESPONSE', TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('OUTDATED', TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('LEAD',     TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('DUE',      TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('OVERDUE',  TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('AD_FAIL',  TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('REPORT',   TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('TASK',     TRUE, FALSE, FALSE, NOW(6), NOW(6)),
    ('PAYMENT',  TRUE, TRUE,  FALSE, NOW(6), NOW(6)),
    ('GENERAL',  TRUE, FALSE, FALSE, NOW(6), NOW(6));

CREATE TABLE export_requests (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    client_id     BIGINT       NULL COMMENT 'NULL = every client',
    status        VARCHAR(10)  NOT NULL COMMENT 'PENDING, READY, FAILED or EXPIRED',
    file_key      VARCHAR(200) NULL,
    file_name     VARCHAR(200) NULL,
    file_size     BIGINT       NULL,
    row_count     INT          NULL,
    expires_at    DATETIME(6)  NULL,
    error_message VARCHAR(300) NULL,
    created_at    DATETIME(6)  NOT NULL,
    updated_at    DATETIME(6)  NOT NULL,
    created_by    BIGINT       NULL,
    updated_by    BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_export_requests_user (created_by, created_at),
    INDEX idx_export_requests_expiry (status, expires_at),
    CONSTRAINT fk_export_requests_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
