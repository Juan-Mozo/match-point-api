package com.juanimozo.match_point_api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchPlayer {
    private Long matchId;
    private Long userId;
    private Integer team;
}