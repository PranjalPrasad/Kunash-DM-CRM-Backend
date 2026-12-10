-- V12: agency billing documents (what the AGENCY bills a client). Kept apart from ad spend tables on purpose.
-- One table holds tax invoices and proformas (doc_type). A proforma becomes CONVERTED and points to the new invoice.
-- bill_to_* is a snapshot of the client at the time of billing, so editing the client later never changes an old invoice.
-- Money: subtotal is before GST. tds_amount is cut on the subtotal (before GST). net_payable = total - tds_amount.

CREATE TABLE invoice_sequences (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    doc_type    VARCHAR(10) NOT NULL,
    fy_label    VARCHAR(7)  NOT NULL COMMENT 'Financial year, for example 2026-27',
    last_number BIGINT      NOT NULL DEFAULT 0,
    created_at  DATETIME(6) NOT NULL,
    updated_at  DATETIME(6) NOT NULL,
    created_by  BIGINT      NULL,
    updated_by  BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_invoice_sequences UNIQUE (doc_type, fy_label)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE invoices (
    id                   BIGINT        NOT NULL AUTO_INCREMENT,
    client_id            BIGINT        NOT NULL,
    doc_type             VARCHAR(10)   NOT NULL,
    number               VARCHAR(30)   NOT NULL,
    status               VARCHAR(20)   NOT NULL,
    issue_date           DATE          NOT NULL,
    due_date             DATE          NOT NULL,
    period_from          DATE          NULL,
    period_to            DATE          NULL,
    bill_to_name         VARCHAR(150)  NOT NULL,
    bill_to_gstin        VARCHAR(15)   NULL,
    bill_to_address      VARCHAR(255)  NULL,
    bill_to_state        VARCHAR(80)   NULL,
    bill_to_email        VARCHAR(190)  NULL,
    bill_to_phone        VARCHAR(20)   NULL,
    subtotal             DECIMAL(12,2) NOT NULL,
    gst_amount           DECIMAL(12,2) NOT NULL,
    cgst_amount          DECIMAL(12,2) NOT NULL DEFAULT 0,
    sgst_amount          DECIMAL(12,2) NOT NULL DEFAULT 0,
    igst_amount          DECIMAL(12,2) NOT NULL DEFAULT 0,
    total                DECIMAL(12,2) NOT NULL,
    tds_percent          DECIMAL(5,2)  NOT NULL DEFAULT 0,
    tds_amount           DECIMAL(12,2) NOT NULL DEFAULT 0,
    net_payable          DECIMAL(12,2) NOT NULL,
    paid_amount          DECIMAL(12,2) NOT NULL DEFAULT 0,
    notes                VARCHAR(500)  NULL,
    sent_at              DATETIME(6)   NULL,
    paid_at              DATETIME(6)   NULL,
    cancelled_at         DATETIME(6)   NULL,
    cancel_reason        VARCHAR(300)  NULL,
    converted_from_id    BIGINT        NULL,
    converted_invoice_id BIGINT        NULL,
    created_at           DATETIME(6)   NOT NULL,
    updated_at           DATETIME(6)   NOT NULL,
    created_by           BIGINT        NULL,
    updated_by           BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_invoices_number UNIQUE (number),
    INDEX idx_invoices_client (client_id, issue_date),
    INDEX idx_invoices_status_due (status, due_date),
    INDEX idx_invoices_period (client_id, doc_type, period_from),
    CONSTRAINT fk_invoices_client FOREIGN KEY (client_id) REFERENCES clients (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE invoice_items (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    client_id   BIGINT        NOT NULL,
    invoice_id  BIGINT        NOT NULL,
    sort_order  INT           NOT NULL DEFAULT 0,
    kind        VARCHAR(10)   NOT NULL,
    description VARCHAR(255)  NOT NULL,
    sac_code    VARCHAR(10)   NULL,
    quantity    DECIMAL(10,2) NOT NULL,
    unit_price  DECIMAL(12,2) NOT NULL,
    gst_percent DECIMAL(5,2)  NOT NULL,
    line_total  DECIMAL(12,2) NOT NULL COMMENT 'quantity x unit price, before GST',
    gst_amount  DECIMAL(12,2) NOT NULL,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    INDEX idx_invoice_items_invoice (invoice_id, sort_order),
    INDEX idx_invoice_items_client (client_id),
    CONSTRAINT fk_invoice_items_invoice FOREIGN KEY (invoice_id) REFERENCES invoices (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- external_id is the Razorpay payment id. It is unique, so a webhook that is sent twice cannot book the money twice.
CREATE TABLE payments (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    client_id   BIGINT        NOT NULL,
    invoice_id  BIGINT        NOT NULL,
    amount      DECIMAL(12,2) NOT NULL,
    mode        VARCHAR(20)   NOT NULL,
    paid_on     DATE          NOT NULL,
    reference   VARCHAR(100)  NULL,
    external_id VARCHAR(100)  NULL,
    notes       VARCHAR(500)  NULL,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_payments_external UNIQUE (external_id),
    INDEX idx_payments_invoice (invoice_id),
    INDEX idx_payments_client_date (client_id, paid_on),
    CONSTRAINT fk_payments_invoice FOREIGN KEY (invoice_id) REFERENCES invoices (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE payment_links (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    client_id   BIGINT        NOT NULL,
    invoice_id  BIGINT        NOT NULL,
    external_id VARCHAR(100)  NOT NULL,
    url         VARCHAR(500)  NOT NULL,
    amount      DECIMAL(12,2) NOT NULL,
    status      VARCHAR(10)   NOT NULL,
    paid_at     DATETIME(6)   NULL,
    created_at  DATETIME(6)   NOT NULL,
    updated_at  DATETIME(6)   NOT NULL,
    created_by  BIGINT        NULL,
    updated_by  BIGINT        NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_payment_links_external UNIQUE (external_id),
    INDEX idx_payment_links_invoice (invoice_id, status),
    CONSTRAINT fk_payment_links_invoice FOREIGN KEY (invoice_id) REFERENCES invoices (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;