CREATE TABLE users (
                       id          NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       first_name  VARCHAR2(100)  NOT NULL,
                       last_name   VARCHAR2(100)  NOT NULL,
                       email       VARCHAR2(255)  NOT NULL UNIQUE,
                       password    VARCHAR2(255)  NOT NULL,
                       created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);