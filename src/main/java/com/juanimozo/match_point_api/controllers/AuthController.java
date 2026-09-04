package com.juanimozo.match_point_api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juanimozo.match_point_api.domain.dto.AuthResponse;
import com.juanimozo.match_point_api.domain.dto.LoginRequest;
import com.juanimozo.match_point_api.services.AuthenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthenticationService authenticationService;

    @PostMapping
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        UserDetails userDetails = authenticationService.authenticate(
            loginRequest.getEmail(), 
            loginRequest.getPassword()
        );
        String tokenValue = authenticationService.generateToken(userDetails);
        AuthResponse authResponse =AuthResponse.builder()
            .token(tokenValue)
            .expiresIn(3600)
            .build();
        return ResponseEntity.ok(authResponse);
    }

}
