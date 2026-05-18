package com.local.service_finder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.local.service_finder.model.UserEntity;
import com.local.service_finder.repository.UserRepository;
import com.local.service_finder.service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register")
    public UserEntity register(@RequestBody UserEntity user) {
        return repo.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody UserEntity user) {
        UserEntity u = userService.login(user.getUsername(), user.getPassword());
        return (u != null) ? "SUCCESS" : "FAIL";
    }
}