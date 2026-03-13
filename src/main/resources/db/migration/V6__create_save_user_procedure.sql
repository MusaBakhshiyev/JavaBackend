CREATE OR REPLACE PROCEDURE save_user(
    p_first_name IN VARCHAR2,
    p_last_name  IN VARCHAR2,
    p_email      IN VARCHAR2,
    p_password   IN VARCHAR2
) AS
BEGIN
INSERT INTO users (first_name, last_name, email, password, created_at)
VALUES (p_first_name, p_last_name, p_email, p_password, CURRENT_TIMESTAMP);
END;