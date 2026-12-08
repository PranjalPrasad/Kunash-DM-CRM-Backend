-- V7_1: tasks and task log (runs after V7 creatives, before V8).
-- related_type + related_id point to a creative, campaign, invoice, lead or media item. No foreign key,
-- because the target tables belong to different steps.
-- assignee_user_id is NULL when nobody could be found (task shows as Unassigned).

CREATE TABLE tasks (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    client_id        BIGINT       NOT NULL,
    title            VARCHAR(200) NOT NULL,
    description      VARCHAR(1000) NULL,
    assignee_user_id BIGINT       NULL,
    priority         VARCHAR(20)  NOT NULL,
    due_date         DATE         NOT NULL,
    status           VARCHAR(20)  NOT NULL,
    source           VARCHAR(20)  NOT NULL,
    related_type     VARCHAR(20)  NULL,
    related_id       BIGINT       NULL,
    completed_at     DATETIME(6)  NULL,
    created_at       DATETIME(6)  NOT NULL,
    updated_at       DATETIME(6)  NOT NULL,
    created_by       BIGINT       NULL,
    updated_by       BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_tasks_client_status (client_id, status),
    INDEX idx_tasks_assignee_status (assignee_user_id, status),
    INDEX idx_tasks_due (due_date),
    INDEX idx_tasks_related (related_type, related_id),
    CONSTRAINT fk_tasks_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_tasks_assignee FOREIGN KEY (assignee_user_id) REFERENCES users (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- Comments and activity lines of a task. Append-only (the app only inserts).
CREATE TABLE task_logs (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    client_id  BIGINT       NOT NULL,
    task_id    BIGINT       NOT NULL,
    kind       VARCHAR(20)  NOT NULL COMMENT 'COMMENT, ACTIVITY or SYSTEM',
    text       VARCHAR(1000) NOT NULL,
    created_at DATETIME(6)  NOT NULL,
    updated_at DATETIME(6)  NOT NULL,
    created_by BIGINT       NULL,
    updated_by BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_task_logs_task (task_id, id),
    INDEX idx_task_logs_client (client_id),
    CONSTRAINT fk_task_logs_task FOREIGN KEY (task_id) REFERENCES tasks (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;