package com.juanimozo.match_point_api;

import java.time.Instant;

import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.domain.UserEntity;

public class TestDataUtil {

    private TestDataUtil() {
        // Private constructor to prevent instantiation
    }
    
    public static UserEntity createTestUser(String username, String email, String passwordHash) {
        return UserEntity.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordHash)
                .createdAt(Instant.now())
                .build();
    }

    public static MatchEntity createTestMatch(UserEntity user, Instant playedAt, int durationSeconds, int winnerTeam) {
        return MatchEntity.builder()
                .user(user)
                .playedAt(playedAt)
                .durationSeconds(durationSeconds)
                .winnerTeam(winnerTeam)
                .build();
    }

}
