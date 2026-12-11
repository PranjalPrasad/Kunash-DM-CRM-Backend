-- V15: AI chat log (Step 18). One row per question asked to the AI assistant.
-- Used for the daily limit per user (protects the Gemini free tier and cost) and to see who uses the feature.
-- The answer text is NOT stored, only its length. The question is stored cut to 500 characters.

CREATE TABLE ai_chat_log (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    user_id       BIGINT       NOT NULL,
    client_id     BIGINT       NULL,
    campaign_id   BIGINT       NULL,
    question      VARCHAR(500) NOT NULL,
    answer_length INT          NOT NULL,
    mode          VARCHAR(10)  NOT NULL COMMENT 'demo or gemini',
    created_at    DATETIME(6)  NOT NULL,
    updated_at    DATETIME(6)  NOT NULL,
    created_by    BIGINT       NULL,
    updated_by    BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_ai_chat_log_user_day (user_id, created_at),
    CONSTRAINT fk_ai_chat_log_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
