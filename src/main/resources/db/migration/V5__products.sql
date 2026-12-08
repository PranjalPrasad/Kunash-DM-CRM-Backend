-- V5: categories (with parent), products, product price history.
-- Money is DECIMAL(12,2). Price history is append-only (the app only inserts).

CREATE TABLE categories (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    client_id  BIGINT       NOT NULL,
    parent_id  BIGINT       NULL,
    name       VARCHAR(100) NOT NULL,
    status     VARCHAR(20)  NOT NULL,
    created_at DATETIME(6)  NOT NULL,
    updated_at DATETIME(6)  NOT NULL,
    created_by BIGINT       NULL,
    updated_by BIGINT       NULL,
    PRIMARY KEY (id),
    INDEX idx_categories_client (client_id),
    INDEX idx_categories_parent (parent_id),
    CONSTRAINT fk_categories_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_categories_parent FOREIGN KEY (parent_id) REFERENCES categories (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE products (
    id            BIGINT         NOT NULL AUTO_INCREMENT,
    client_id     BIGINT         NOT NULL,
    category_id   BIGINT         NULL,
    name          VARCHAR(150)   NOT NULL,
    type          VARCHAR(20)    NOT NULL,
    unit          VARCHAR(40)    NULL,
    description   VARCHAR(1000)  NULL,
    regular_price DECIMAL(12, 2) NOT NULL,
    offer_price   DECIMAL(12, 2) NULL COMMENT 'NULL = no offer running',
    status        VARCHAR(20)    NOT NULL,
    created_at    DATETIME(6)    NOT NULL,
    updated_at    DATETIME(6)    NOT NULL,
    created_by    BIGINT         NULL,
    updated_by    BIGINT         NULL,
    PRIMARY KEY (id),
    INDEX idx_products_client (client_id),
    INDEX idx_products_category (category_id),
    INDEX idx_products_client_status (client_id, status),
    CONSTRAINT fk_products_client FOREIGN KEY (client_id) REFERENCES clients (id) ON DELETE CASCADE,
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- created_at / created_by of a row = when and who changed the price.
CREATE TABLE product_price_history (
    id                BIGINT         NOT NULL AUTO_INCREMENT,
    client_id         BIGINT         NOT NULL,
    product_id        BIGINT         NOT NULL,
    old_regular_price DECIMAL(12, 2) NULL COMMENT 'NULL on the first row (product added)',
    old_offer_price   DECIMAL(12, 2) NULL,
    new_regular_price DECIMAL(12, 2) NOT NULL,
    new_offer_price   DECIMAL(12, 2) NULL,
    reason            VARCHAR(300)   NOT NULL,
    created_at        DATETIME(6)    NOT NULL,
    updated_at        DATETIME(6)    NOT NULL,
    created_by        BIGINT         NULL,
    updated_by        BIGINT         NULL,
    PRIMARY KEY (id),
    INDEX idx_pph_product (product_id, id),
    INDEX idx_pph_client (client_id),
    CONSTRAINT fk_pph_product FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;