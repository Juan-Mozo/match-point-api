package com.juanimozo.match_point_api.dao;

import java.util.Optional;

import com.juanimozo.match_point_api.domain.User;

public interface UserDao {
    
   public void create(User user);

   Optional<User> findOne(Long id);

}
