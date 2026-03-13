package com.example.backendlearning.mapper.rowmapper;

import com.example.backendlearning.entity.User;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import javax.swing.tree.TreePath;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

@Component
public class UserRowMapper implements RowMapper<User> {

    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {

        Timestamp ts = rs.getTimestamp("created_at");

       return User.builder()
               .id(rs.getLong("id"))
               .firstName(rs.getString("first_name"))
               .lastName(rs.getString("last_name"))
               .email(rs.getString("email"))
               .password(rs.getString("password"))
               .createdAt(ts!=null? ts.toLocalDateTime() : null)
               .roles(new ArrayList<>())
               .build();
    }
}
