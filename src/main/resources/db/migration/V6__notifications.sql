-- V6: notifications (in-app inbox). One row = one message for one user.
-- Email / WhatsApp senders (Step 11) reuse the same message; only the in-app copy is stored here.

CREATE TABLE notifications (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    user_id    BIGINT       NOT NULL COMMENT 'Who receives it',
    client_id  BIGINT       NULL COMMENT 'Client this is about (NULL = general)',
    type       VARCHAR(30)  NOT NULL,
    title      VARCHAR(150) NOT NULL,
    message    VARCHAR(500) NULL,
    target_id  BIGINT       NULL COMMENT 'Creative / invoice / lead / task id the message is about',
    link_url   VARCHAR(255) NULL COMMENT 'Page to open when the user clicks it',
    is_read    TINYINT(1)   NOT NULL DEFAULT 0,
    read_at    DATETIME(6)  NULL,
    created_at DATETIME(6)  NOT NULL,
    updated_at DATETIME(6)  NOT NULL,
    created_by BIGINT       NULL,
    updated_by BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_notifications_user_read (user_id, is_read, id),
    INDEX idx_notifications_user_type (user_id, type),
    INDEX idx_notifications_client (client_id),
    CONSTRAINT fk_notifications_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_notifications_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;