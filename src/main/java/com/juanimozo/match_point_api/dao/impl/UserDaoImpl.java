package com.juanimozo.match_point_api.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.UserDao;
import com.juanimozo.match_point_api.domain.User;

public class UserDaoImpl implements UserDao {
    
    private final JdbcTemplate jdbcTemplate;

    public UserDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(User user) {
        jdbcTemplate.update(
            "INSERT INTO users (id, username, email, password_hash, created_at) VALUES (?, ?, ?, ?, ?)",
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getPasswordHash(),
            user.getCreatedAt()
        );
    }

    @Override
    public Optional<User> findOne(Long id) {
        List<User> results = jdbcTemplate.query(
            "SELECT id, username, email, password_hash, created_at FROM users WHERE id = ? LIMIT 1",
            new UserRowMapper(),
            id
        );
        return results.stream().findFirst();
    }

    public static class UserRowMapper implements org.springframework.jdbc.core.RowMapper<User> {

        @Override
        public User mapRow(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
            return User.builder()
                .id(rs.getLong("id"))
                .username(rs.getString("username"))
                .email(rs.getString("email"))
                .passwordHash(rs.getString("password_hash"))
                .createdAt(rs.getString("created_at"))
                .build();
        }

    }

}
