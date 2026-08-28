package com.juanimozo.match_point_api.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.dao.MatchDao;
import com.juanimozo.match_point_api.domain.Match;

public class MatchDaoImpl implements MatchDao {
    
    private final JdbcTemplate jdbcTemplate;

    public MatchDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Match match) {
        jdbcTemplate.update(
            "INSERT INTO matches (id, user_id, played_at, duration_seconds, court_name, winner_team) VALUES (?, ?, ?, ?, ?, ?)",
            match.getId(),
            match.getUserId(),
            match.getPlayedAt(),
            match.getDurationSeconds(),
            match.getCourtName(),
            match.getWinnerTeam()
        );
    }
    

}
