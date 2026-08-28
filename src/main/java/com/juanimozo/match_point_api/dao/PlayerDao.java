package com.juanimozo.match_point_api.dao;

import java.util.Optional;

import com.juanimozo.match_point_api.domain.Player;

public interface PlayerDao {
    
    public void create(Player player);

    Optional<Player> findOne(Long id);

}
