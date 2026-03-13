CREATE TABLE user_roles (
                            user_id NUMBER REFERENCES users(id),
                            role_id NUMBER REFERENCES roles(id),
                            PRIMARY KEY (user_id, role_id)  -- one user can't have same role twice
);