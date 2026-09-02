package com.juanimozo.match_point_api.services.impl;

import org.springframework.stereotype.Service;

import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.repositories.MatchRepository;
import com.juanimozo.match_point_api.services.MatchService;

@Service
public class MatchServiceImpl implements MatchService {

    private MatchRepository matchRepository;

    public MatchServiceImpl(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @Override
    public MatchEntity createMatch(MatchEntity match) {
        return matchRepository.save(match);
    }
    


}
