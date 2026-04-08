package com.recipeapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/user")
public class UserController {

    @PostMapping("/login")
    public String login(@RequestBody String username) {
        return "Login successful: " + username;
    }
}