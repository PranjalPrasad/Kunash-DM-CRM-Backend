-- V11: agency pricing. This is what the AGENCY charges a client (not the client's own product prices).
-- plan_prices keeps every price of a plan with the date it starts, so a price change can be set for a future
-- date and old invoices never change. client_plans keeps the plan history of a client (one row per period).
-- client_plan_addons are the monthly add-ons of one client_plans row.

CREATE TABLE plans (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    name        VARCHAR(100)  NOT NULL,
    description VARCHAR(500)  NULL,
    features    VARCHAR(1000) NULL COMMENT 'One feature per line',
    active      TINYINT(1)    NOT NULL DEFAULT 1,
    sort_order  INT           NOT NULL DEFAULT 0,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_plans_name UNIQUE (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE plan_prices (
    id             BIGINT        NOT NULL AUTO_INCREMENT,
    plan_id        BIGINT        NOT NULL,
    monthly_price  DECIMAL(12,2) NOT NULL,
    setup_fee      DECIMAL(12,2) NOT NULL DEFAULT 0,
    gst_percent    DECIMAL(5,2)  NOT NULL DEFAULT 18,
    effective_from DATE          NOT NULL,
    created_at     DATETIME(6)   NOT NULL,
    updated_at     DATETIME(6)   NOT NULL,
    created_by     BIGINT        NULL,
    updated_by     BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_plan_prices UNIQUE (plan_id, effective_from),
    CONSTRAINT fk_plan_prices_plan FOREIGN KEY (plan_id) REFERENCES plans (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- billing_type: MONTHLY (added to every monthly invoice) or ONE_TIME (added to one invoice by hand)
CREATE TABLE addons (
    id           BIGINT        NOT NULL AUTO_INCREMENT,
    name         VARCHAR(100)  NOT NULL,
    description  VARCHAR(500)  NULL,
    price        DECIMAL(12,2) NOT NULL,
    billing_type VARCHAR(10)   NOT NULL,
    gst_percent  DECIMAL(5,2)  NOT NULL DEFAULT 18,
    active       TINYINT(1)    NOT NULL DEFAULT 1,
    created_at   DATETIME(6)   NOT NULL,
    updated_at   DATETIME(6)   NOT NULL,
    created_by   BIGINT        NULL,
    updated_by   BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_addons_name UNIQUE (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- custom_monthly_price replaces the plan price for this client. discount_percent is taken off the plan price.
-- Only one of the two can be set. end_date empty = still running.
CREATE TABLE client_plans (
    id                   BIGINT        NOT NULL AUTO_INCREMENT,
    client_id            BIGINT        NOT NULL,
    plan_id              BIGINT        NOT NULL,
    custom_monthly_price DECIMAL(12,2) NULL,
    discount_percent     DECIMAL(5,2)  NULL,
    waive_setup_fee      TINYINT(1)    NOT NULL DEFAULT 0,
    start_date           DATE          NOT NULL,
    end_date             DATE          NULL,
    notes                VARCHAR(500)  NULL,
    created_at           DATETIME(6)   NOT NULL,
    updated_at           DATETIME(6)   NOT NULL,
    created_by           BIGINT        NULL,
    updated_by           BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_client_plans_client (client_id, start_date),
    INDEX idx_client_plans_plan (plan_id),
    CONSTRAINT fk_client_plans_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_client_plans_plan FOREIGN KEY (plan_id) REFERENCES plans (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE client_plan_addons (
    id             BIGINT      NOT NULL AUTO_INCREMENT,
    client_id      BIGINT      NOT NULL,
    client_plan_id BIGINT      NOT NULL,
    addon_id       BIGINT      NOT NULL,
    quantity       INT         NOT NULL DEFAULT 1,
    created_at     DATETIME(6) NOT NULL,
    updated_at     DATETIME(6) NOT NULL,
    created_by     BIGINT      NULL,
    updated_by     BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_client_plan_addons UNIQUE (client_plan_id, addon_id),
    INDEX idx_client_plan_addons_addon (addon_id),
    CONSTRAINT fk_cpa_client_plan FOREIGN KEY (client_plan_id) REFERENCES client_plans (id) ON DELETE CASCADE,
    CONSTRAINT fk_cpa_addon FOREIGN KEY (addon_id) REFERENCES addons (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
