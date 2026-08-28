package com.juanimozo.match_point_api.dao.impl;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.TestDataUtil;
import com.juanimozo.match_point_api.domain.Player;

@ExtendWith(MockitoExtension.class)
public class PlayerDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private PlayerDaoImpl underTest;

    @Test
    public void testThatCreatesPlayerGeneratesCorrectSql() {
        Player player = TestDataUtil.createTestPlayer();
        underTest.create(player);

        verify(jdbcTemplate).update(
            ArgumentMatchers.eq("INSERT INTO players (id, user_id, name) VALUES (?, ?, ?)"),
            ArgumentMatchers.eq(1L), ArgumentMatchers.eq(1L), ArgumentMatchers.eq("Juan Perez")
        );
    }

    @Test
    public void testThatFinds1GeneratesCorrectSql() {
        underTest.findOne(1L);

        verify(jdbcTemplate).query(
            ArgumentMatchers.eq("SELECT id, user_id, name FROM players WHERE id = ? LIMIT 1"),
            ArgumentMatchers.<PlayerDaoImpl.PlayerRowMapper>any(),
            ArgumentMatchers.eq(1L)
        );
    }
    

}
