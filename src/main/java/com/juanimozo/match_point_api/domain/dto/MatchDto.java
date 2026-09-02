package com.juanimozo.match_point_api.domain.dto;

import java.time.Instant;

import com.juanimozo.match_point_api.domain.UserEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchDto {

    private Long id;

    private UserEntity user;

    private Instant playedAt;

    private Integer durationSeconds;

    private String courtName;

    private Integer winnerTeam;

}
