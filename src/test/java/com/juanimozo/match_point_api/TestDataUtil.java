package com.juanimozo.match_point_api;

import java.time.Instant;

import com.juanimozo.match_point_api.domain.Match;
import com.juanimozo.match_point_api.domain.Player;
import com.juanimozo.match_point_api.domain.User;

public class TestDataUtil {

    private TestDataUtil() {
        // Private constructor to prevent instantiation
    }

    public static Match createTestMatch() {
        return Match.builder()
                .playedAt(Instant.parse("2023-06-01T10:00:00Z"))
                .durationSeconds(4000)
                .courtName(null)
                .winnerTeam(1)
                .build();
    }

    public static Player createTestPlayer() {
        return Player.builder()
                .name("Juan Perez")
                .build();
    }
    
    public static User createTestUser() {
        return User.builder()
                .username("juan perez")
                .email("juan.perez@example.com")
                .passwordHash("hashed_password")
                .createdAt(Instant.parse("2023-06-01T10:00:00Z"))
                .build();
    }
    
}
