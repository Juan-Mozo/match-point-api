package com.juanimozo.match_point_api.dao;

import java.util.Optional;

import com.juanimozo.match_point_api.domain.Match;

public interface MatchDao {

    public void create(Match match);

    Optional<Match> findOne(Long id);
    
}
