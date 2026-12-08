-- V6_1: media library (folders and files).
-- Flyway cannot read a version like "6b", so this file is V6_1 (runs after V6, before V7).
-- The file itself lives in storage (disk or R2). The database keeps only the storage key.

CREATE TABLE media_folders (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    client_id  BIGINT       NOT NULL,
    name       VARCHAR(100) NOT NULL,
    created_at DATETIME(6)  NOT NULL,
    updated_at DATETIME(6)  NOT NULL,
    created_by BIGINT       NULL,
    updated_by BIGINT       NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uq_media_folders_client_name (client_id, name),
    CONSTRAINT fk_media_folders_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE media_files (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    client_id    BIGINT       NOT NULL,
    folder_id    BIGINT       NULL,
    name         VARCHAR(200) NOT NULL COMMENT 'Display name, can be renamed',
    stored_path  VARCHAR(255) NOT NULL COMMENT 'Storage key, for example 12/ab12.png',
    thumb_path   VARCHAR(255) NULL COMMENT 'Thumbnail storage key (images only)',
    media_type   VARCHAR(20)  NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    size_bytes   BIGINT       NOT NULL,
    width        INT          NULL,
    height       INT          NULL,
    tags         VARCHAR(500) NULL COMMENT 'Comma separated',
    created_at   DATETIME(6)  NOT NULL,
    updated_at   DATETIME(6)  NOT NULL,
    created_by   BIGINT       NULL,
    updated_by   BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_media_files_client_folder (client_id, folder_id),
    INDEX idx_media_files_client_type (client_id, media_type),
    CONSTRAINT fk_media_files_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_media_files_folder FOREIGN KEY (folder_id) REFERENCES media_folders (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;