package com.juanimozo.match_point_api.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.PlayerDao;
import com.juanimozo.match_point_api.domain.Player;

public class PlayerDaoImpl implements PlayerDao {

    private final JdbcTemplate jdbcTemplate;

    public PlayerDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Player player) {
        jdbcTemplate.update(
            "INSERT INTO players (id, user_id, name) VALUES (?, ?, ?)",
            player.getId(),
            player.getUserId(),
            player.getName()
        );
    }

}
