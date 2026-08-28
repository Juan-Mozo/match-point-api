package com.juanimozo.match_point_api.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.juanimozo.match_point_api.dao.MatchDao;
import com.juanimozo.match_point_api.domain.Match;

@Component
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

    @Override
    public Optional<Match> findOne(Long id) {
        List<Match> results = jdbcTemplate.query(
            "SELECT id, user_id, played_at, duration_seconds, court_name, winner_team FROM matches WHERE id = ? LIMIT 1",
            new MatchRowMapper(),
            id
        );
        return results.stream().findFirst();
    }

    public static class MatchRowMapper implements RowMapper<Match> {

        @Override
        public Match mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Match.builder()
                .id(rs.getLong("id"))
                .userId(rs.getLong("user_id"))
                .playedAt(rs.getString("played_at"))
                .durationSeconds(rs.getInt("duration_seconds"))
                .courtName(rs.getString("court_name"))
                .winnerTeam(rs.getInt("winner_team"))
                .build();
        }

    }
    

}
