package com.juanimozo.match_point_api.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.juanimozo.match_point_api.domain.Match;
import com.juanimozo.match_point_api.domain.User;

public interface MatchRepository extends CrudRepository<Match, Long> {
    List<Match> findAllByUser(User user);
}
