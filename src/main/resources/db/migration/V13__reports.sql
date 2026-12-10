-- V13: report schedules and export history (Step 16).
-- report_schedules: a saved report that is emailed on a schedule. ScheduledReportJob (Step 18) reads active rows whose next_run_on has come.
-- export_jobs: one row for every report file a user downloaded (who, what, which period). The file itself is not kept.
-- client_id of export_jobs is NULL when the user exported "all my clients".

CREATE TABLE report_schedules (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    client_id    BIGINT       NOT NULL,
    name         VARCHAR(120) NOT NULL,
    frequency    VARCHAR(10)  NOT NULL COMMENT 'DAILY, WEEKLY or MONTHLY',
    day_of_week  TINYINT      NULL COMMENT '1 = Monday ... 7 = Sunday, only for WEEKLY',
    day_of_month TINYINT      NULL COMMENT '1 to 28, only for MONTHLY',
    report_range VARCHAR(20)  NOT NULL COMMENT 'LAST_7_DAYS, LAST_30_DAYS, LAST_MONTH or MONTH_TO_DATE',
    file_format  VARCHAR(10)  NOT NULL COMMENT 'PDF, CSV or XLSX',
    recipients   VARCHAR(500) NOT NULL COMMENT 'Email addresses separated by comma',
    active       BOOLEAN      NOT NULL DEFAULT TRUE,
    next_run_on  DATE         NOT NULL,
    last_run_at  DATETIME(6)  NULL,
    created_at   DATETIME(6)  NOT NULL,
    updated_at   DATETIME(6)  NOT NULL,
    created_by   BIGINT       NULL,
    updated_by   BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_report_schedules_client (client_id),
    INDEX idx_report_schedules_due (active, next_run_on),
    CONSTRAINT fk_report_schedules_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE export_jobs (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    client_id   BIGINT       NULL,
    campaign_id BIGINT       NULL,
    report_type VARCHAR(30)  NOT NULL COMMENT 'PERFORMANCE',
    file_format VARCHAR(10)  NOT NULL,
    period_from DATE         NOT NULL,
    period_to   DATE         NOT NULL,
    file_name   VARCHAR(200) NOT NULL,
    file_size   BIGINT       NOT NULL,
    row_count   INT          NOT NULL,
    created_at  DATETIME(6)  NOT NULL,
    updated_at  DATETIME(6)  NOT NULL,
    created_by  BIGINT       NULL,
    updated_by  BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_export_jobs_user (created_by, id),
    INDEX idx_export_jobs_client (client_id),
    CONSTRAINT fk_export_jobs_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE SET NULL,
    CONSTRAINT fk_export_jobs_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns (id) ON DELETE SET NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
