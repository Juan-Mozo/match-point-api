package com.juanimozo.match_point_api.dao.impl;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import com.juanimozo.match_point_api.domain.User;


@ExtendWith(MockitoExtension.class)
public class UserDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private UserDaoImpl underTest;

    @Test
    public void testThatCreatesUserGeneratesCorrectSql() {
        User user = User.builder()
                .id(1L)
                .username("juan perez")
                .email("juan.perez@example.com")
                .passwordHash("hashed_password")
                .createdAt("2023-06-01T10:00:00Z")
                .build();

        underTest.create(user);

        verify(jdbcTemplate).update(
            ArgumentMatchers.eq("INSERT INTO users (id, username, email, password_hash, created_at) VALUES (?, ?, ?, ?, ?)"),
            ArgumentMatchers.eq(1L), ArgumentMatchers.eq("juan perez"), ArgumentMatchers.eq("juan.perez@example.com"), ArgumentMatchers.eq("hashed_password"), ArgumentMatchers.eq("2023-06-01T10:00:00Z")
        );
    }

}