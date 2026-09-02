package com.juanimozo.match_point_api.mappers.impl;

import org.springframework.stereotype.Component;

import com.juanimozo.match_point_api.domain.UserEntity;
import com.juanimozo.match_point_api.domain.dto.UserDto;
import com.juanimozo.match_point_api.mappers.Mapper;

@Component
public class UserMapperImpl implements Mapper<UserEntity, UserDto> {

    @Override
    public UserDto mapTo(UserEntity user) {
        if (user == null) {
            return null;
        }
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .passwordHash(user.getPasswordHash())
                .createdAt(user.getCreatedAt())
                .build();
    }

    @Override
    public UserEntity mapFrom(UserDto userDto) {
        if (userDto == null) {
            return null;
        }
        return UserEntity.builder()
                .id(userDto.getId())
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .passwordHash(userDto.getPasswordHash())
                .createdAt(userDto.getCreatedAt())
                .build();
    }
    
}
