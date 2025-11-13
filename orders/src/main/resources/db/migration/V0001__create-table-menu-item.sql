CREATE TABLE menu_items
(
    id                BIGINT PRIMARY KEY,
    name              VARCHAR(100)  NOT NULL,
    description       VARCHAR(1000),
    category          ENUM('ENTREES', 'MAIN_DISHES', 'BEVERAGES', 'DESSERTS') NOT NULL CHECK (category IN ('ENTREES', 'MAIN_DISHES', 'BEVERAGES', 'DESSERTS')),
    price             DECIMAL(9, 2) NOT NULL,
    promotional_price DECIMAL(9, 2)
);

CREATE TABLE menu_items_SEQ
(
    next_val BIGINT
);
