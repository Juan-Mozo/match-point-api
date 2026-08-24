package com.juanimozo.match_point_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatchPointController {

    @GetMapping(path = "/hello")
    public String hello() {
        return "Hello, World!";
    }

}
