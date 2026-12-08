-- V7: creatives, versions, approval history, comments.
-- campaign_id has NO foreign key yet: the campaigns table is created in Step 12 (V9), which adds the key.
-- approvals is append-only (the app only inserts): it is the proof of who approved which version and when.

CREATE TABLE creatives (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    client_id        BIGINT       NOT NULL,
    product_id       BIGINT       NULL COMMENT 'Product whose price this ad shows. A price change makes the creative Outdated',
    campaign_id      BIGINT       NULL,
    title            VARCHAR(150) NOT NULL,
    format           VARCHAR(20)  NOT NULL,
    current_version  INT          NOT NULL,
    status           VARCHAR(30)  NOT NULL,
    offer            VARCHAR(200) NULL,
    caption          VARCHAR(500) NULL,
    link_url         VARCHAR(500) NULL,
    outdated_reason  VARCHAR(500) NULL,
    submitted_at     DATETIME(6)  NULL COMMENT 'When it went to Waiting for approval (days waiting)',
    decided_by_name  VARCHAR(150) NULL COMMENT 'Client person who approved the current version',
    decided_at       DATETIME(6)  NULL,
    created_at       DATETIME(6)  NOT NULL,
    updated_at       DATETIME(6)  NOT NULL,
    created_by       BIGINT       NULL,
    updated_by       BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_creatives_client_status (client_id, status),
    INDEX idx_creatives_product (product_id),
    INDEX idx_creatives_campaign (campaign_id),
    CONSTRAINT fk_creatives_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_creatives_product FOREIGN KEY (product_id) REFERENCES products (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE creative_versions (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    client_id   BIGINT       NOT NULL,
    creative_id BIGINT       NOT NULL,
    version_no  INT          NOT NULL,
    note        VARCHAR(300) NULL,
    offer       VARCHAR(200) NULL,
    caption     VARCHAR(500) NULL,
    link_url    VARCHAR(500) NULL,
    created_at  DATETIME(6)  NOT NULL,
    updated_at  DATETIME(6)  NOT NULL,
    created_by  BIGINT       NULL,
    updated_by  BIGINT       NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uq_creative_versions (creative_id, version_no),
    INDEX idx_creative_versions_client (client_id),
    CONSTRAINT fk_creative_versions_creative FOREIGN KEY (creative_id) REFERENCES creatives (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- Which media files make up one version (1 for image or video, 2 to 10 for a carousel).
CREATE TABLE creative_version_media (
    id                  BIGINT      NOT NULL AUTO_INCREMENT,
    client_id           BIGINT      NOT NULL,
    creative_version_id BIGINT      NOT NULL,
    media_file_id       BIGINT      NOT NULL,
    sort_order          INT         NOT NULL,
    created_at          DATETIME(6) NOT NULL,
    updated_at          DATETIME(6) NOT NULL,
    created_by          BIGINT      NULL,
    updated_by          BIGINT      NULL,
    PRIMARY KEY (id),
    INDEX idx_cvm_version (creative_version_id, sort_order),
    INDEX idx_cvm_media (media_file_id),
    CONSTRAINT fk_cvm_version FOREIGN KEY (creative_version_id) REFERENCES creative_versions (id) ON DELETE CASCADE,
    CONSTRAINT fk_cvm_media FOREIGN KEY (media_file_id) REFERENCES media_files (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE approvals (
    id                 BIGINT       NOT NULL AUTO_INCREMENT,
    client_id          BIGINT       NOT NULL,
    creative_id        BIGINT       NOT NULL,
    version_no         INT          NOT NULL,
    action             VARCHAR(30)  NOT NULL,
    comment            VARCHAR(500) NULL,
    decided_by_name    VARCHAR(150) NULL COMMENT 'Client person (for APPROVED and CHANGES_REQUESTED)',
    recorded_by_agency TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '1 = agency staff typed in the client decision',
    created_at         DATETIME(6)  NOT NULL,
    updated_at         DATETIME(6)  NOT NULL,
    created_by         BIGINT       NULL,
    updated_by         BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_approvals_creative (creative_id, id),
    INDEX idx_approvals_client (client_id),
    CONSTRAINT fk_approvals_creative FOREIGN KEY (creative_id) REFERENCES creatives (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE creative_comments (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    client_id   BIGINT        NOT NULL,
    creative_id BIGINT        NOT NULL,
    text        VARCHAR(1000) NOT NULL,
    author_role VARCHAR(30)   NOT NULL,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_creative_comments_creative (creative_id, id),
    INDEX idx_creative_comments_client (client_id),
    CONSTRAINT fk_creative_comments_creative FOREIGN KEY (creative_id) REFERENCES creatives (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;