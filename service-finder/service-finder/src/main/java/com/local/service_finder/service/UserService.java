package com.local.service_finder.service;

import com.local.service_finder.model.UserEntity;
import com.local.service_finder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public UserEntity register(UserEntity user) {
        return repo.save(user);
    }

    public UserEntity login(String username, String password) {
        UserEntity user = repo.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}