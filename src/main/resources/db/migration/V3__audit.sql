-- V3: audit log. Append-only: the application only ever INSERTs and SELECTs.
-- Each row stores the SHA-256 of the previous row (prev_hash) and its own hash.
-- unique prev_hash = two rows can never claim the same predecessor (no forks in the chain).
--
-- Recommended for production: connect the app with a MySQL user that has no UPDATE or DELETE on this table:
--   GRANT SELECT, INSERT ON kunash_crm.audit_logs TO 'kunash_app'@'localhost';
-- (and give that user full rights on the other tables)

CREATE TABLE audit_logs (
    id            BIGINT        NOT NULL AUTO_INCREMENT,
    category      VARCHAR(30)   NOT NULL,
    client_id     BIGINT        NULL,
    target_id     BIGINT        NULL,
    actor_user_id BIGINT        NULL COMMENT 'NULL = done by the system (scheduler, webhook, failed login)',
    actor_name    VARCHAR(120)  NOT NULL,
    actor_role    VARCHAR(30)   NULL,
    details       VARCHAR(1000) NOT NULL,
    prev_hash     CHAR(64)      NOT NULL,
    hash          CHAR(64)      NOT NULL,
    created_at    DATETIME(6)   NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_audit_hash UNIQUE (hash),
    CONSTRAINT uk_audit_prev_hash UNIQUE (prev_hash),
    INDEX idx_audit_category (category, created_at),
    INDEX idx_audit_client (client_id, created_at),
    INDEX idx_audit_actor (actor_user_id, created_at),
    INDEX idx_audit_created (created_at)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;