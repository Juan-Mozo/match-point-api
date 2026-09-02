package com.juanimozo.match_point_api.mappers.impl;

import com.juanimozo.match_point_api.domain.PlayerEntity;
import com.juanimozo.match_point_api.domain.dto.PlayerDto;
import com.juanimozo.match_point_api.mappers.Mapper;

public class PlayerMapperImpl implements Mapper<PlayerEntity, PlayerDto> {

    @Override
    public PlayerDto mapTo(PlayerEntity player) {
        if (player == null) {
            return null;
        }
        return PlayerDto.builder()
                .id(player.getId())
                .name(player.getName())
                .build();
    }

    @Override
    public PlayerEntity mapFrom(PlayerDto playerDto) {
        if (playerDto == null) {
            return null;
        }
        return PlayerEntity.builder()
                .id(playerDto.getId())
                .name(playerDto.getName())
                .build();
    }
    
}
