package com.juanimozo.match_point_api.domain.dto;

import com.juanimozo.match_point_api.domain.UserEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlayerDto {

    private Long id;

    private UserEntity user;

    private String name;
}
