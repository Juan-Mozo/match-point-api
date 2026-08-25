package com.juanimozo.match_point_api.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.PlayerDao;

public class PlayerDaoImpl implements PlayerDao {

    private final JdbcTemplate jdbcTemplate;

    public PlayerDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

}
