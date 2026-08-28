package com.juanimozo.match_point_api;

import com.juanimozo.match_point_api.domain.Match;
import com.juanimozo.match_point_api.domain.Player;
import com.juanimozo.match_point_api.domain.User;

public class TestDataUtil {

    private TestDataUtil() {
        // Private constructor to prevent instantiation
    }

    public static Match createTestMatch() {
        return Match.builder()
                .id(1L)
                .userId(1L)
                .playedAt("2023-06-01T10:00:00Z")
                .durationSeconds(4000)
                .courtName(null)
                .winnerTeam(1)
                .build();
    }

    public static Player createTestPlayer() {
        return Player.builder()
                .id(1L)
                .userId(1L)
                .name("Juan Perez")
                .build();
    }
    
    public static User createTestUser() {
        return User.builder()
                .id(1L)
                .username("juan perez")
                .email("juan.perez@example.com")
                .passwordHash("hashed_password")
                .createdAt("2023-06-01T10:00:00Z")
                .build();
    }
    
}
