-- V4: clients, client contacts, communication timeline.
-- Also adds the foreign keys that V2 promised (users.client_id, user_client_access.client_id -> clients.id).

CREATE TABLE clients (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    name            VARCHAR(150) NOT NULL,
    industry        VARCHAR(80)  NULL,
    contact_name    VARCHAR(120) NULL,
    phone           VARCHAR(20)  NULL,
    email           VARCHAR(190) NULL,
    website         VARCHAR(190) NULL,
    gstin           VARCHAR(15)  NULL,
    address         VARCHAR(255) NULL,
    city            VARCHAR(80)  NULL,
    state           VARCHAR(80)  NULL,
    service_scope   VARCHAR(255) NULL,
    payment_method  VARCHAR(60)  NULL,
    manager_user_id BIGINT       NULL COMMENT 'Agency manager who looks after this client',
    status          VARCHAR(20)  NOT NULL,
    client_since    DATE         NULL,
    created_at      DATETIME(6)  NOT NULL,
    updated_at      DATETIME(6)  NOT NULL,
    created_by      BIGINT       NULL,
    updated_by      BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_clients_name UNIQUE (name),
    INDEX idx_clients_status (status),
    INDEX idx_clients_manager (manager_user_id),
    CONSTRAINT fk_clients_manager FOREIGN KEY (manager_user_id) REFERENCES users (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE client_contacts (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    client_id   BIGINT       NOT NULL,
    name        VARCHAR(120) NOT NULL,
    designation VARCHAR(80)  NULL,
    phone       VARCHAR(20)  NULL,
    email       VARCHAR(190) NULL,
    is_primary  TINYINT(1)   NOT NULL DEFAULT 0,
    created_at  DATETIME(6)  NOT NULL,
    updated_at  DATETIME(6)  NOT NULL,
    created_by  BIGINT       NULL,
    updated_by  BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_contacts_client (client_id),
    CONSTRAINT fk_contacts_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE communications (
    id                 BIGINT       NOT NULL AUTO_INCREMENT,
    client_id          BIGINT       NOT NULL,
    type               VARCHAR(30)  NOT NULL,
    via                VARCHAR(30)  NULL,
    direction          VARCHAR(10)  NULL COMMENT 'IN = client to us, OUT = us to client',
    comm_date          DATE         NOT NULL,
    title              VARCHAR(200) NOT NULL,
    detail             TEXT         NULL,
    change_text        TEXT         NULL COMMENT 'What changed (Requirement change only)',
    due_date           DATE         NULL COMMENT 'Commitment only',
    done               TINYINT(1)   NOT NULL DEFAULT 0,
    done_at            DATETIME(6)  NULL,
    logged_by_user_id  BIGINT       NULL,
    logged_by_name     VARCHAR(120) NOT NULL,
    created_at         DATETIME(6)  NOT NULL,
    updated_at         DATETIME(6)  NOT NULL,
    created_by         BIGINT       NULL,
    updated_by         BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_comm_client_date (client_id, comm_date),
    INDEX idx_comm_client_type (client_id, type, done),
    CONSTRAINT fk_comm_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

ALTER TABLE users ADD CONSTRAINT fk_users_client FOREIGN KEY (client_id) REFERENCES clients (id);
ALTER TABLE user_client_access ADD CONSTRAINT fk_uca_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE;