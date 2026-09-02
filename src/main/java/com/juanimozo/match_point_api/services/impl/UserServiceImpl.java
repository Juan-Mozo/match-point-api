package com.juanimozo.match_point_api.services.impl;

import org.springframework.stereotype.Service;

import com.juanimozo.match_point_api.domain.UserEntity;
import com.juanimozo.match_point_api.repositories.UserRepository;
import com.juanimozo.match_point_api.services.UserService;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity createUser(UserEntity user) {
        return userRepository.save(user);
    }
    
}
