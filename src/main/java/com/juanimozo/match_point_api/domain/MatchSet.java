package com.juanimozo.match_point_api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchSet {
    private Long id;
    private Long matchId;
    private Integer setNumber;
    private Integer team1Score;
    private Integer team2Score;
}