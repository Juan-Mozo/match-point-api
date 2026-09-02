package com.juanimozo.match_point_api.repositories;

import org.springframework.data.repository.CrudRepository;

import com.juanimozo.match_point_api.domain.PlayerEntity;

public interface PlayerRepository extends CrudRepository<PlayerEntity, Long> {
    
}
