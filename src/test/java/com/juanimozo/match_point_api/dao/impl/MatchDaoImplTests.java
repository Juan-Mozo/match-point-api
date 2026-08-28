package com.juanimozo.match_point_api.dao.impl;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.TestDataUtil;
import com.juanimozo.match_point_api.domain.Match;

@ExtendWith(MockitoExtension.class)
public class MatchDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private MatchDaoImpl underTest;

    @Test
    public void testThatCreatesMatchGeneratesCorrectSql() {
        Match match = TestDataUtil.createTestMatch();

        underTest.create(match);

        verify(jdbcTemplate).update(
            eq("INSERT INTO matches (id, user_id, played_at, duration_seconds, court_name, winner_team) VALUES (?, ?, ?, ?, ?, ?)"),
            eq(1L), eq(1L), eq("2023-06-01T10:00:00Z"), eq(4000), eq(null), eq(1)
        );
    }

    @Test
    public void testThatFinds1GeneratesCorrectSql() {
        underTest.findOne(1L);

        verify(jdbcTemplate).query(
            eq("SELECT id, user_id, played_at, duration_seconds, court_name, winner_team FROM matches WHERE id = ? LIMIT 1"),
            ArgumentMatchers.<MatchDaoImpl.MatchRowMapper>any(),
            eq(1L)
        );
    }

}