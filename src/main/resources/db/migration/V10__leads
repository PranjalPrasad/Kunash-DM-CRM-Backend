-- V10: pipeline stages, follow-up rules, leads and lead activities.
-- pipeline_stages and activity_rules belong to the whole agency (not to one client), like the localStorage settings of leads.js.
-- Lead stage kinds: OPEN (still working), WON, LOST. New leads always land in the first active OPEN stage.
-- lead_activities is append-only: the app only inserts.

CREATE TABLE pipeline_stages (
    id         BIGINT      NOT NULL AUTO_INCREMENT,
    name       VARCHAR(60) NOT NULL,
    sort_order INT         NOT NULL,
    kind       VARCHAR(10) NOT NULL,
    active     TINYINT(1)  NOT NULL DEFAULT 1,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    created_by BIGINT      NULL,
    updated_by BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_pipeline_stages_name UNIQUE (name),
    INDEX idx_pipeline_stages_sort (sort_order)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

INSERT INTO pipeline_stages (name, sort_order, kind, active, created_at, updated_at) VALUES
    ('New',       1, 'OPEN', 1, NOW(6), NOW(6)),
    ('Contacted', 2, 'OPEN', 1, NOW(6), NOW(6)),
    ('Qualified', 3, 'OPEN', 1, NOW(6), NOW(6)),
    ('Won',       4, 'WON',  1, NOW(6), NOW(6)),
    ('Lost',      5, 'LOST', 1, NOW(6), NOW(6));

-- follow_up_days: next follow-up is set this many days after an activity.
-- max_attempts: unanswered attempts allowed in a row (since the lead last answered) before the app blocks more.
CREATE TABLE activity_rules (
    id             BIGINT      NOT NULL AUTO_INCREMENT,
    activity_type  VARCHAR(20) NOT NULL,
    follow_up_days INT         NOT NULL,
    max_attempts   INT         NOT NULL,
    created_at     DATETIME(6) NOT NULL,
    updated_at     DATETIME(6) NOT NULL,
    created_by     BIGINT      NULL,
    updated_by     BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_activity_rules_type UNIQUE (activity_type)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

INSERT INTO activity_rules (activity_type, follow_up_days, max_attempts, created_at, updated_at) VALUES
    ('CALL',     1, 5, NOW(6), NOW(6)),
    ('WHATSAPP', 1, 5, NOW(6), NOW(6)),
    ('EMAIL',    2, 5, NOW(6), NOW(6)),
    ('MEETING',  7, 5, NOW(6), NOW(6));

CREATE TABLE leads (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    client_id           BIGINT       NOT NULL,
    campaign_id         BIGINT       NULL,
    form_link_id        BIGINT       NULL,
    external_lead_id    VARCHAR(80)  NULL COMMENT 'Meta lead id. Stops the same lead being saved twice',
    name                VARCHAR(150) NOT NULL,
    phone               VARCHAR(20)  NULL COMMENT '10 digit mobile when valid, else digits as given',
    email               VARCHAR(150) NULL,
    city                VARCHAR(100) NULL,
    source              VARCHAR(20)  NOT NULL,
    stage_id            BIGINT       NOT NULL,
    owner_user_id       BIGINT       NULL,
    score               INT          NOT NULL DEFAULT 0,
    attempts            INT          NOT NULL DEFAULT 0 COMMENT 'Unanswered attempts since the lead last answered',
    contact_count       INT          NOT NULL DEFAULT 0,
    interested          TINYINT(1)   NOT NULL DEFAULT 0,
    next_follow_up_date DATE         NULL,
    last_activity_at    DATETIME(6)  NULL,
    received_at         DATETIME(6)  NOT NULL,
    is_test             TINYINT(1)   NOT NULL DEFAULT 0,
    notes               VARCHAR(500) NULL,
    lost_reason         VARCHAR(200) NULL,
    created_at          DATETIME(6)  NOT NULL,
    updated_at          DATETIME(6)  NOT NULL,
    created_by          BIGINT       NULL,
    updated_by          BIGINT       NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_leads_external UNIQUE (client_id, external_lead_id),
    INDEX idx_leads_client_stage (client_id, stage_id),
    INDEX idx_leads_client_phone (client_id, phone),
    INDEX idx_leads_owner_followup (owner_user_id, next_follow_up_date),
    INDEX idx_leads_campaign (campaign_id),
    INDEX idx_leads_stage (stage_id),
    CONSTRAINT fk_leads_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_leads_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE SET NULL,
    CONSTRAINT fk_leads_form_link FOREIGN KEY (form_link_id) REFERENCES meta_form_links (id) ON DELETE SET NULL,
    CONSTRAINT fk_leads_stage FOREIGN KEY (stage_id) REFERENCES pipeline_stages (id),
    CONSTRAINT fk_leads_owner FOREIGN KEY (owner_user_id) REFERENCES users (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE lead_activities (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    client_id           BIGINT       NOT NULL,
    lead_id             BIGINT       NOT NULL,
    type                VARCHAR(20)  NOT NULL,
    outcome             VARCHAR(20)  NULL,
    note                VARCHAR(500) NULL,
    next_follow_up_date DATE         NULL COMMENT 'Follow-up date this activity set',
    created_at          DATETIME(6)  NOT NULL,
    updated_at          DATETIME(6)  NOT NULL,
    created_by          BIGINT       NULL,
    updated_by          BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_lead_activities_lead (lead_id, id),
    INDEX idx_lead_activities_client (client_id),
    CONSTRAINT fk_lead_activities_lead FOREIGN KEY (lead_id) REFERENCES leads (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
