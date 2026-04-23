package com.studentportal.backend.controller;

import com.studentportal.backend.model.User;
import com.studentportal.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping
    public User login(@RequestBody User u) {

        User user =
                repo.findByUsernameAndPassword(
                        u.getUsername(),
                        u.getPassword()
                );

        return user;
    }
}