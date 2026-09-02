package com.juanimozo.match_point_api.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.domain.UserEntity;

public interface MatchRepository extends CrudRepository<MatchEntity, Long> {
    List<MatchEntity> findAllByUser(UserEntity user);
}
