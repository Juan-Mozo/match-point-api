package com.juanimozo.match_point_api.mappers.impl;

import org.springframework.stereotype.Component;

import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.domain.dto.MatchDto;
import com.juanimozo.match_point_api.mappers.Mapper;

@Component
public class MatchMapperImpl implements Mapper<MatchEntity, MatchDto> {

    @Override
    public MatchDto mapTo(MatchEntity match) {
        if (match == null) {
            return null;
        }
        return MatchDto.builder()
                .id(match.getId())
                .user(match.getUser())
                .playedAt(match.getPlayedAt())
                .durationSeconds(match.getDurationSeconds())
                .courtName(match.getCourtName())
                .winnerTeam(match.getWinnerTeam())
                .build();
    }

    @Override
    public MatchEntity mapFrom(MatchDto matchDto) {
        if (matchDto == null) {
            return null;
        }
        return MatchEntity.builder()
                .id(matchDto.getId())
                .user(matchDto.getUser())
                .playedAt(matchDto.getPlayedAt())
                .durationSeconds(matchDto.getDurationSeconds())
                .courtName(matchDto.getCourtName())
                .winnerTeam(matchDto.getWinnerTeam())
                .build();
    }
    
}
