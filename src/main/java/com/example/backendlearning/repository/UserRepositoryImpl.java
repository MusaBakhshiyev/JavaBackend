package com.example.backendlearning.repository;

import com.example.backendlearning.entity.User;
import com.example.backendlearning.mapper.rowmapper.UserRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final UserRowMapper userRowMapper;
    private final RoleRepository roleRepository;

    @Qualifier("getUserById")
    private final SimpleJdbcCall getUserById;

    @Qualifier("saveUser")
    private final SimpleJdbcCall saveUser;


    @Override
    public List<User> findAll() {
        String sql = """
                SELECT * FROM users
                """;
        List<User> users = namedParameterJdbcTemplate.query(sql, userRowMapper);

        // load roles for each user
        users.forEach(user -> user.setRoles(roleRepository.findRolesByUserId(user.getId())));

        return users;
    }

    @Override
    public Optional<User> findById(Long id) {
        String sql = """
                SELECT * FROM users WHERE id = :id
                """;
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        Optional<User> user = namedParameterJdbcTemplate.query(sql, params, userRowMapper)
                .stream()
                .findFirst();

        // load roles
        user.ifPresent(u -> u.setRoles(roleRepository.findRolesByUserId(u.getId())));
        return user;
    }

    @Override
    public User save(User user) {
        String sql = """
                INSERT INTO users (first_name, last_name, email, password)
                VALUES (:firstName, :lastName, :email, :password)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("firstName", user.getFirstName())
                .addValue("lastName", user.getLastName())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword());

        namedParameterJdbcTemplate.update(sql, params, keyHolder, new String[]{"ID"});
        user.setId(keyHolder.getKey().longValue());
        return user;
    }

    @Override
    public User update(User user) {
        String sql = """
                UPDATE users SET
                    first_name = :firstName,
                    last_name  = :lastName,
                    email      = :email,
                    password   = :password
                WHERE id = :id
                """;
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("firstName", user.getFirstName())
                .addValue("lastName", user.getLastName())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword())
                .addValue("id", user.getId());

        namedParameterJdbcTemplate.update(sql, params);
        return findById(user.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE id = :id";
        SqlParameterSource params = new MapSqlParameterSource("id", id);
        namedParameterJdbcTemplate.update(sql, params);
    }

    @Override
    public Optional<User> getUserByIdProcedure(Long id) {
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("P_ID", id);

        Map<String, Object> result = getUserById.execute(params);
        List<User> users = (List<User>) result.get("result");

        Optional<User> user = users
                .stream()
                .findFirst();

        // load roles
        user.ifPresent(u -> u.setRoles(roleRepository.findRolesByUserId(u.getId())));
        return user;
    }

    @Override
    public User saveUserProcedure(User user) {

        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("P_FIRST_NAME", user.getFirstName())
                .addValue("P_LAST_NAME", user.getLastName())
                .addValue("P_EMAIL", user.getEmail())
                .addValue("P_PASSWORD", user.getPassword());

        saveUser.execute(params);

        return user;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        String sql = """
                SELECT * FROM users
                WHERE email = :email
                """;
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("email", email);

        Optional<User> user = namedParameterJdbcTemplate.query(sql, params, userRowMapper)
                .stream()
                .findFirst();

        // load roles
        user.ifPresent(u -> u.setRoles(roleRepository.findRolesByUserId(u.getId())));
        return user;
    }
}

