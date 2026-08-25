package com.juanimozo.match_point_api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Match {
    private Long id;
    private Long userId;
    private String playedAt;
    private Integer durationSeconds;
    private String courtName;
    private Integer winnerTeam;
}
