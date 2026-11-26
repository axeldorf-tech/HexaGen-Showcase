-- =============================================================================
-- HexaGen-Showcase: E-Commerce Sample Schema (3 Tables)
-- Standard ANSI SQL compatible with H2, MySQL, and PostgreSQL
-- Designed to fit within the HexaGen v2.0.0 Free tier limit (3 tables)
-- =============================================================================

CREATE TABLE customer (
    id BIGINT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    active BOOLEAN NOT NULL,
    created_at TIMESTAMP
);

CREATE TABLE product (
    id BIGINT PRIMARY KEY,
    sku VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description VARCHAR(500),
    unit_price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE customer_order (
    id BIGINT PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    order_code VARCHAR(40) NOT NULL UNIQUE,
    total_amount DECIMAL(12,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    ordered_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_customer_order_customer FOREIGN KEY (customer_id) REFERENCES customer (id)
);
