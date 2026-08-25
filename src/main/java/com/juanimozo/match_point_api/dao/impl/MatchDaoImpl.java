package com.juanimozo.match_point_api.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.MatchDao;

public class MatchDaoImpl implements MatchDao {
    
    private final JdbcTemplate jdbcTemplate;

    public MatchDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

}
