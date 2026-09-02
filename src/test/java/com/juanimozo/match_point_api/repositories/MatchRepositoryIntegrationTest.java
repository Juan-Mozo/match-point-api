package com.juanimozo.match_point_api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.domain.UserEntity;

@SpringBootTest
public class MatchRepositoryIntegrationTest {
    
    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testThatGetMatchesFromSpecificUserReturnsTheCorrectMatches() {
        UserEntity targetUser = userRepository.save(UserEntity.builder()
                .username("target-user")
                .email("target.user@example.com")
                .passwordHash("hash-1")
                .createdAt(Instant.parse("2023-06-01T10:00:00Z"))
                .build());

        UserEntity otherUser = userRepository.save(UserEntity.builder()
                .username("other-user")
                .email("other.user@example.com")
                .passwordHash("hash-2")
                .createdAt(Instant.parse("2023-06-02T10:00:00Z"))
                .build());

        MatchEntity firstMatch = matchRepository.save(MatchEntity.builder()
                .user(targetUser)
                .playedAt(Instant.parse("2023-06-03T10:00:00Z"))
                .durationSeconds(1800)
                .winnerTeam(1)
                .build());

        MatchEntity secondMatch = matchRepository.save(MatchEntity.builder()
                .user(targetUser)
                .playedAt(Instant.parse("2023-06-04T10:00:00Z"))
                .durationSeconds(2100)
                .winnerTeam(2)
                .build());

        matchRepository.save(MatchEntity.builder()
                .user(otherUser)
                .playedAt(Instant.parse("2023-06-05T10:00:00Z"))
                .durationSeconds(2400)
                .winnerTeam(1)
                .build());

        List<MatchEntity> matchesForTargetUser = matchRepository.findAllByUser(targetUser);

        assertThat(matchesForTargetUser).hasSize(2);
        assertThat(matchesForTargetUser)
                .extracting(MatchEntity::getId)
                .containsExactlyInAnyOrder(firstMatch.getId(), secondMatch.getId());
    }
}
