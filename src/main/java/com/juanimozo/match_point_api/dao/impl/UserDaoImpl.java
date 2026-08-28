package com.juanimozo.match_point_api.dao.impl;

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

}
