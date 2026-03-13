CREATE TABLE products (
                          id          NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          name        VARCHAR2(100)    NOT NULL,
                          description VARCHAR2(500)    NOT NULL,
                          price       NUMBER(10,2)     NOT NULL,
                          stock       NUMBER(10)       NOT NULL
);