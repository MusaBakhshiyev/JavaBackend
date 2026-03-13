CREATE TABLE orders (
                        id          NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        user_id     NUMBER                              NOT NULL REFERENCES users(id),
                        ordered_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                        status      VARCHAR2(50)                        NOT NULL
);