CREATE TABLE IF NOT EXISTS payments
(
    id       BIGINT PRIMARY KEY,
    amount   DECIMAL(9, 2) NOT NULL,
    status   ENUM('CREATED', 'CONFIRMED', 'CANCELED') NOT NULL CHECK (status IN ('CREATED', 'CONFIRMED', 'CANCELED')),
    order_id BIGINT        NOT NULL
);

CREATE TABLE IF NOT EXISTS payments_SEQ
(
    next_val BIGINT
);