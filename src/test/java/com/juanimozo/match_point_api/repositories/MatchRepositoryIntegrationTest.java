package com.juanimozo.match_point_api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.juanimozo.match_point_api.domain.Match;
import com.juanimozo.match_point_api.domain.User;

@SpringBootTest
public class MatchRepositoryIntegrationTest {
    
    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testThatGetMatchesFromSpecificUserReturnsTheCorrectMatches() {
        User targetUser = userRepository.save(User.builder()
                .username("target-user")
                .email("target.user@example.com")
                .passwordHash("hash-1")
                .createdAt(Instant.parse("2023-06-01T10:00:00Z"))
                .build());

        User otherUser = userRepository.save(User.builder()
                .username("other-user")
                .email("other.user@example.com")
                .passwordHash("hash-2")
                .createdAt(Instant.parse("2023-06-02T10:00:00Z"))
                .build());

        Match firstMatch = matchRepository.save(Match.builder()
                .user(targetUser)
                .playedAt(Instant.parse("2023-06-03T10:00:00Z"))
                .durationSeconds(1800)
                .winnerTeam(1)
                .build());

        Match secondMatch = matchRepository.save(Match.builder()
                .user(targetUser)
                .playedAt(Instant.parse("2023-06-04T10:00:00Z"))
                .durationSeconds(2100)
                .winnerTeam(2)
                .build());

        matchRepository.save(Match.builder()
                .user(otherUser)
                .playedAt(Instant.parse("2023-06-05T10:00:00Z"))
                .durationSeconds(2400)
                .winnerTeam(1)
                .build());

        List<Match> matchesForTargetUser = matchRepository.findAllByUser(targetUser);

        assertThat(matchesForTargetUser).hasSize(2);
        assertThat(matchesForTargetUser)
                .extracting(Match::getId)
                .containsExactlyInAnyOrder(firstMatch.getId(), secondMatch.getId());
    }
}
