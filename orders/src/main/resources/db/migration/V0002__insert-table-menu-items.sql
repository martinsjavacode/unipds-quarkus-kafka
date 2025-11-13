-- MAIN_DISHES
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (1, 'Sanduíche de Presunto do Chaves', 'Sanduíche de presunto simples, mas feito com muito amor.',
        'MAIN_DISHES', 3.50, 2.99);

-- DRINK
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (2, 'Refresco do Chaves', 'Suco de limão, que parece de tamarindo, mas tinha gosto de groselha.', 'BEVERAGES',
        2.99, NULL);

-- Entradas
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (3, 'Tostadas do Seu Madruga', 'Tostadas levemente queimadas e crocantes, estilo Seu Madruga.', 'ENTREES', 5.99,
        NULL),
       (4, 'Salada de Pepino da Dona Clotilde', 'Salada fresca de pepino temperada com limão e especiarias.',
        'ENTREES', 6.99, 5.99);

-- Mais MAIN_DISHES
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (5, 'Torta de Frango da Dona Florinda', 'Torta de frango com recheio cremoso e massa crocante.',
        'MAIN_DISHES', 12.99, 10.99),
       (6, 'Pipoca do Quico', 'Balde de pipoca preparado com carinho pelo Quico.', 'MAIN_DISHES', 4.99, 3.99);

-- Mais DRINK
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (7, 'Água de Jamaica', 'Água aromatizada com hibisco e toque de açúcar.', 'BEVERAGES', 2.50, 2.00),
       (8, 'Café da Dona Florinda', 'Café forte para começar o dia com energia.', 'BEVERAGES', 1.99, 1.50);

-- DESSERTS
INSERT INTO menu_items (id, name, description, category, price, promotional_price)
VALUES (9, 'Churros do Chaves', 'Churros recheados com doce de leite, clássicos e irresistíveis.', 'DESSERTS', 4.99,
        3.99),
       (10, 'Gelatina Colorida do Nhonho', 'Gelatina de várias cores, a sobremesa favorita do Nhonho.', 'DESSERTS',
        3.50, 2.99),
       (11, 'Bolo de Chocolate da Dona Clotilde', 'Bolo de chocolate com cobertura de brigadeiro.', 'DESSERTS', 5.99,
        4.99);

INSERT INTO menu_items_SEQ (next_val)
VALUES (12);
