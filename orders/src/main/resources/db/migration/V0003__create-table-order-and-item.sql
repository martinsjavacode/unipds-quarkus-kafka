-- Order
CREATE TABLE orders
(
    id              BIGINT PRIMARY KEY,
    created_at      DATETIME     NOT NULL,
    status          ENUM('PLACED', 'PAYED', 'CONFIRMED', 'READY', 'OUT_FOR_DELIVERY', 'DELIVERY') NOT NULL
        CHECK (status IN ('PLACED', 'PAYED', 'CONFIRMED', 'READY', 'OUT_FOR_DELIVERY', 'DELIVERY')),
    client_name     VARCHAR(100) NOT NULL,
    client_document VARCHAR(14)  NOT NULL,
    client_phone    VARCHAR(16)  NOT NULL,
    client_address  VARCHAR(300) NOT NULL
);

CREATE TABLE orders_SEQ
(
    next_val BIGINT
);

-- OrderItem
CREATE TABLE order_items
(
    id          BIGINT PRIMARY KEY,
    quantity    BIGINT        NOT NULL,
    unit_amount DECIMAL(9, 2) NOT NULL,
    observation VARCHAR(300),
    order_id    BIGINT        NOT NULL,
    menu_item_id BIGINT        NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders (id),
    FOREIGN KEY (menu_item_id) REFERENCES menu_items (id)
);

CREATE TABLE order_items_SEQ
(
    next_val BIGINT
);
