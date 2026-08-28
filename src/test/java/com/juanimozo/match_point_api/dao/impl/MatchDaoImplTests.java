package com.juanimozo.match_point_api.dao.impl;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.domain.Match;

@ExtendWith(MockitoExtension.class)
public class MatchDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private MatchDaoImpl underTest;

    @Test
    public void testThatCreatesMatchGeneratesCorrectSql() {
        Match match = Match.builder()
                .id(1L)
                .userId(1L)
                .playedAt("2023-06-01T10:00:00Z")
                .durationSeconds(4000)
                .courtName(null)
                .winnerTeam(1)
                .build();

        underTest.create(match);

        verify(jdbcTemplate).update(
            ArgumentMatchers.eq("INSERT INTO matches (id, user_id, played_at, duration_seconds, court_name, winner_team) VALUES (?, ?, ?, ?, ?, ?)"),
            ArgumentMatchers.eq(1L), ArgumentMatchers.eq(1L), ArgumentMatchers.eq("2023-06-01T10:00:00Z"), ArgumentMatchers.eq(4000), ArgumentMatchers.eq(null), ArgumentMatchers.eq(1)
        );
    }

}