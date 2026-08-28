package com.juanimozo.match_point_api.dao.impl;

import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional<Player> findOne(Long id) {
        List<Player> results = jdbcTemplate.query(
            "SELECT id, user_id, name FROM players WHERE id = ? LIMIT 1",
            new PlayerRowMapper(),
            id
        );
        return results.stream().findFirst();
    }

    public static class PlayerRowMapper implements org.springframework.jdbc.core.RowMapper<Player> {

        @Override
        public Player mapRow(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
            return Player.builder()
                .id(rs.getLong("id"))
                .userId(rs.getLong("user_id"))
                .name(rs.getString("name"))
                .build();
        }

    }

}
