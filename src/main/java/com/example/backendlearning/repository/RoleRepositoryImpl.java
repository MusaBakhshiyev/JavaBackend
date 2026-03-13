package com.example.backendlearning.repository;

import com.example.backendlearning.entity.Role;
import com.example.backendlearning.mapper.rowmapper.RoleRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class RoleRepositoryImpl implements RoleRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final RoleRowMapper roleRowMapper;

    @Override
    public List<Role> findRolesByUserId(Long userId) {
        String query = """ 
                SELECT r.* FROM roles r 
                JOIN user_roles ur ON ur.role_id = r.id
                WHERE ur.user_id = :userId
                """;
        SqlParameterSource params = new MapSqlParameterSource("userId", userId);
        return namedParameterJdbcTemplate.query(query, params, roleRowMapper);
    }

    @Override
    public Optional<Role> findByName(String name) {
        String query = """
                SELECT * FROM roles
                WHERE name = :name
                """;
        SqlParameterSource params = new MapSqlParameterSource("name", name);
        return namedParameterJdbcTemplate.query(query, params, roleRowMapper).stream().findFirst();
    }

    @Override
    public void assignRoleToUser(Long userId, Long roleId) {
        String query = """
                INSERT INTO user_roles (user_id, role_id) 
                VALUES(:userId, :roleId)
                """;
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("userId", userId)
                .addValue("roleId", roleId);

        namedParameterJdbcTemplate.update(query, params);
    }
}
