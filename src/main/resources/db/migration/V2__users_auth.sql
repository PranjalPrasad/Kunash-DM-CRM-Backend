-- V2: users, client access, login attempts, MFA secrets, refresh tokens.
-- Every table has id + created_at/updated_at/created_by/updated_by (BaseEntity).
-- clients table arrives in V4: until then client_id columns are plain BIGINT.
-- V4 adds the foreign keys (users.client_id and user_client_access.client_id -> clients.id).

CREATE TABLE users (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    email               VARCHAR(190) NOT NULL,
    password_hash       VARCHAR(100) NOT NULL,
    full_name           VARCHAR(120) NOT NULL,
    phone               VARCHAR(20)  NULL,
    role                VARCHAR(30)  NOT NULL,
    status              VARCHAR(20)  NOT NULL,
    client_id           BIGINT       NULL COMMENT 'Only for CLIENT_ADMIN and CLIENT_VIEWER: their one client',
    mfa_enabled         TINYINT(1)   NOT NULL DEFAULT 0,
    failed_login_count  INT          NOT NULL DEFAULT 0,
    locked_until        DATETIME(6)  NULL,
    last_login_at       DATETIME(6)  NULL,
    password_changed_at DATETIME(6)  NULL,
    -- used by the invite (Step 4) and forgot-password flows; kept here so V2 is written once
    invite_token_hash   VARCHAR(64)  NULL,
    invite_expires_at   DATETIME(6)  NULL,
    reset_token_hash    VARCHAR(64)  NULL,
    reset_expires_at    DATETIME(6)  NULL,
    created_at          DATETIME(6)  NOT NULL,
    updated_at          DATETIME(6)  NOT NULL,
    created_by          BIGINT       NULL,
    updated_by          BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_users_email UNIQUE (email),
    INDEX idx_users_role (role),
    INDEX idx_users_status (status),
    INDEX idx_users_client_id (client_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE user_client_access (
    id         BIGINT      NOT NULL AUTO_INCREMENT,
    user_id    BIGINT      NOT NULL,
    client_id  BIGINT      NOT NULL,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    created_by BIGINT      NULL,
    updated_by BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_user_client UNIQUE (user_id, client_id),
    INDEX idx_uca_client_id (client_id),
    CONSTRAINT fk_uca_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE login_attempts (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    email          VARCHAR(190) NOT NULL,
    user_id        BIGINT       NULL,
    success        TINYINT(1)   NOT NULL,
    failure_reason VARCHAR(60)  NULL,
    ip_address     VARCHAR(45)  NULL,
    user_agent     VARCHAR(255) NULL,
    created_at     DATETIME(6)  NOT NULL,
    updated_at     DATETIME(6)  NOT NULL,
    created_by     BIGINT       NULL,
    updated_by     BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_login_attempts_email (email, created_at),
    INDEX idx_login_attempts_ip (ip_address, created_at),
    INDEX idx_login_attempts_user (user_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE mfa_secrets (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    user_id          BIGINT       NOT NULL,
    secret_encrypted VARCHAR(255) NOT NULL COMMENT 'AES-GCM encrypted TOTP secret',
    verified         TINYINT(1)   NOT NULL DEFAULT 0,
    verified_at      DATETIME(6)  NULL,
    created_at       DATETIME(6)  NOT NULL,
    updated_at       DATETIME(6)  NOT NULL,
    created_by       BIGINT       NULL,
    updated_by       BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_mfa_user UNIQUE (user_id),
    CONSTRAINT fk_mfa_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE refresh_tokens (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    user_id             BIGINT       NOT NULL,
    token_hash          VARCHAR(64)  NOT NULL COMMENT 'SHA-256 of the token. The token itself is never stored',
    expires_at          DATETIME(6)  NOT NULL COMMENT 'Idle timeout: moves forward on every refresh',
    absolute_expires_at DATETIME(6)  NOT NULL COMMENT 'Hard limit: user must sign in again after this',
    revoked             TINYINT(1)   NOT NULL DEFAULT 0,
    ip_address          VARCHAR(45)  NULL,
    user_agent          VARCHAR(255) NULL,
    created_at          DATETIME(6)  NOT NULL,
    updated_at          DATETIME(6)  NOT NULL,
    created_by          BIGINT       NULL,
    updated_by          BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_refresh_token_hash UNIQUE (token_hash),
    INDEX idx_refresh_user (user_id),
    INDEX idx_refresh_absolute_expiry (absolute_expires_at),
    CONSTRAINT fk_refresh_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- Seed: one OWNER. Password: Owner@12345  (BCrypt cost 12). CHANGE IT after the first login.
INSERT INTO users (email, password_hash, full_name, role, status, mfa_enabled, failed_login_count,
                   password_changed_at, created_at, updated_at)
VALUES ('owner@kunashmedia.com',
        '$2a$12$JUmlOeootqTlvQLG06lCb.s.DjFpluRLbmUy2k.Ydb73RKlMB6R6u',
        'Agency Owner', 'OWNER', 'ACTIVE', 0, 0,
        NOW(6), NOW(6), NOW(6));