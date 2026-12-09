-- V9: campaigns, campaign creatives, daily metrics, experiments, learnings.
-- Also adds the foreign keys that V7 (creatives) and V8 (meta_form_links) could not add yet.
-- campaigns.status uses the CampaignStatus enum names (DRAFT, WAITING_FOR_APPROVAL, APPROVED, SCHEDULED, ACTIVE, PAUSED, COMPLETED).

CREATE TABLE campaigns (
    id                   BIGINT        NOT NULL AUTO_INCREMENT,
    client_id            BIGINT        NOT NULL,
    name                 VARCHAR(150)  NOT NULL,
    platform             VARCHAR(20)   NOT NULL,
    objective            VARCHAR(60)   NULL,
    status               VARCHAR(30)   NOT NULL,
    budget               DECIMAL(12,2) NOT NULL COMMENT 'Total budget for the whole campaign in INR',
    start_date           DATE          NOT NULL,
    end_date             DATE          NOT NULL,
    owner_user_id        BIGINT        NULL COMMENT 'Ads manager who runs it',
    ad_account_id        BIGINT        NULL,
    external_campaign_id VARCHAR(80)   NULL COMMENT 'Id of the campaign on Meta once published',
    notes                VARCHAR(500)  NULL,
    submitted_at         DATETIME(6)   NULL,
    decided_by_name      VARCHAR(150)  NULL COMMENT 'Client person who approved',
    decided_at           DATETIME(6)   NULL,
    published_at         DATETIME(6)   NULL,
    created_at           DATETIME(6)   NOT NULL,
    updated_at           DATETIME(6)   NOT NULL,
    created_by           BIGINT        NULL,
    updated_by           BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_campaigns_client_status (client_id, status),
    INDEX idx_campaigns_status_start (status, start_date),
    INDEX idx_campaigns_status_end (status, end_date),
    INDEX idx_campaigns_owner (owner_user_id),
    CONSTRAINT fk_campaigns_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_campaigns_owner FOREIGN KEY (owner_user_id) REFERENCES users (id),
    CONSTRAINT fk_campaigns_adacc FOREIGN KEY (ad_account_id) REFERENCES ad_accounts (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- Which creatives are used by a campaign. A campaign can only go live when every one of them is Approved.
CREATE TABLE campaign_creatives (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    client_id   BIGINT      NOT NULL,
    campaign_id BIGINT      NOT NULL,
    creative_id BIGINT      NOT NULL,
    created_at  DATETIME(6) NOT NULL,
    updated_at  DATETIME(6) NOT NULL,
    created_by  BIGINT      NULL,
    updated_by  BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_campaign_creatives UNIQUE (campaign_id, creative_id),
    INDEX idx_campaign_creatives_creative (creative_id),
    INDEX idx_campaign_creatives_client (client_id),
    CONSTRAINT fk_cc_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE CASCADE,
    CONSTRAINT fk_cc_creative FOREIGN KEY (creative_id) REFERENCES creatives (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- One row per campaign per day. source = MANUAL (typed in) or SYNC (daily job, Step 18).
CREATE TABLE campaign_metrics (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    client_id   BIGINT        NOT NULL,
    campaign_id BIGINT        NOT NULL,
    metric_date DATE          NOT NULL,
    spend       DECIMAL(12,2) NOT NULL DEFAULT 0,
    impressions BIGINT        NOT NULL DEFAULT 0,
    reach       BIGINT        NOT NULL DEFAULT 0,
    clicks      BIGINT        NOT NULL DEFAULT 0,
    leads       BIGINT        NOT NULL DEFAULT 0,
    conversions BIGINT        NOT NULL DEFAULT 0,
    source      VARCHAR(20)   NOT NULL,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_campaign_metrics UNIQUE (campaign_id, metric_date),
    INDEX idx_campaign_metrics_client (client_id, metric_date),
    CONSTRAINT fk_cm_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE experiments (
    id                BIGINT       NOT NULL AUTO_INCREMENT,
    client_id         BIGINT       NOT NULL,
    campaign_id       BIGINT       NOT NULL,
    name              VARCHAR(150) NOT NULL,
    hypothesis        VARCHAR(500) NULL,
    variable_name     VARCHAR(100) NULL COMMENT 'What is tested: creative, copy, audience, offer...',
    status            VARCHAR(20)  NOT NULL,
    winner_variant_id BIGINT       NULL,
    started_on        DATE         NOT NULL,
    ended_on          DATE         NULL,
    created_at        DATETIME(6)  NOT NULL,
    updated_at        DATETIME(6)  NOT NULL,
    created_by        BIGINT       NULL,
    updated_by        BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_experiments_campaign (campaign_id, id),
    INDEX idx_experiments_client (client_id),
    CONSTRAINT fk_experiments_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE experiment_variants (
    id            BIGINT        NOT NULL AUTO_INCREMENT,
    client_id     BIGINT        NOT NULL,
    experiment_id BIGINT        NOT NULL,
    label         VARCHAR(60)   NOT NULL,
    creative_id   BIGINT        NULL,
    spend         DECIMAL(12,2) NOT NULL DEFAULT 0,
    impressions   BIGINT        NOT NULL DEFAULT 0,
    clicks        BIGINT        NOT NULL DEFAULT 0,
    leads         BIGINT        NOT NULL DEFAULT 0,
    conversions   BIGINT        NOT NULL DEFAULT 0,
    created_at    DATETIME(6)   NOT NULL,
    updated_at    DATETIME(6)   NOT NULL,
    created_by    BIGINT        NULL,
    updated_by    BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_experiment_variants_exp (experiment_id),
    CONSTRAINT fk_ev_experiment FOREIGN KEY (experiment_id) REFERENCES experiments (id) ON DELETE CASCADE,
    CONSTRAINT fk_ev_creative FOREIGN KEY (creative_id) REFERENCES creatives (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- What the agency learned. Written by hand or automatically when an experiment winner is chosen.
CREATE TABLE learnings (
    id            BIGINT        NOT NULL AUTO_INCREMENT,
    client_id     BIGINT        NOT NULL,
    campaign_id   BIGINT        NULL,
    experiment_id BIGINT        NULL,
    text          VARCHAR(1000) NOT NULL,
    created_at    DATETIME(6)   NOT NULL,
    updated_at    DATETIME(6)   NOT NULL,
    created_by    BIGINT        NULL,
    updated_by    BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_learnings_client (client_id, id),
    CONSTRAINT fk_learnings_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_learnings_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE SET NULL,
    CONSTRAINT fk_learnings_experiment FOREIGN KEY (experiment_id) REFERENCES experiments (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- No campaign existed before this file, so any campaign_id saved earlier was empty or a placeholder. Clear it, then add the keys.
UPDATE creatives SET campaign_id = NULL WHERE campaign_id IS NOT NULL;
UPDATE meta_form_links SET campaign_id = NULL WHERE campaign_id IS NOT NULL;

ALTER TABLE creatives
    ADD CONSTRAINT fk_creatives_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE SET NULL;
ALTER TABLE meta_form_links
    ADD CONSTRAINT fk_mfl_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE SET NULL;
