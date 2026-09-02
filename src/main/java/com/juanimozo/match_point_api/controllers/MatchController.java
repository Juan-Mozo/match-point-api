package com.juanimozo.match_point_api.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.juanimozo.match_point_api.domain.dto.MatchDto;
import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.mappers.Mapper;
import com.juanimozo.match_point_api.services.MatchService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class MatchController {

    private final MatchService matchService;

    private Mapper<MatchEntity, MatchDto> matchMapper;

    public MatchController(MatchService matchService, Mapper<MatchEntity, MatchDto> matchMapper) {
        this.matchService = matchService;
        this.matchMapper = matchMapper;
    }
    
    @PostMapping(path = "/matches")
    public ResponseEntity<MatchDto> createMatch(@RequestBody MatchDto match) {
        MatchEntity matchEntity = matchMapper.mapFrom(match);
        MatchEntity savedMatchEntity = matchService.createMatch(matchEntity);
        return new ResponseEntity<>(matchMapper.mapTo(savedMatchEntity), HttpStatus.CREATED);
    }
    

}
