package com.juanimozo.match_point_api.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.UserDao;

public class UserDaoImpl implements UserDao {
    
    private final JdbcTemplate jdbcTemplate;

    public UserDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

}
