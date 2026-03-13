CREATE TABLE order_items (
                             id          NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             order_id    NUMBER          NOT NULL REFERENCES orders(id),
                             product_id  NUMBER          NOT NULL REFERENCES products(id),
                             quantity    NUMBER(10)      NOT NULL,
                             unit_price  NUMBER(10,2)    NOT NULL
);