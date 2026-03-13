CREATE TABLE roles (
                       id   NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       name VARCHAR2(50) NOT NULL UNIQUE
);