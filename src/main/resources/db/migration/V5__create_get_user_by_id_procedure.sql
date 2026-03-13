CREATE OR REPLACE FUNCTION get_user_by_id(
    p_id IN NUMBER
) RETURN SYS_REFCURSOR AS
    v_cursor SYS_REFCURSOR;
BEGIN
    OPEN v_cursor FOR
        SELECT * FROM users WHERE id = p_id;
    RETURN v_cursor;
END;