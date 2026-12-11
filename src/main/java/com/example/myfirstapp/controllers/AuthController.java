package com.example.myfirstapp.controllers;

import com.example.myfirstapp.dtos.LoginResponse;
import com.example.myfirstapp.models.test.User;
import com.example.myfirstapp.services.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    final
    AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody User user) {
        return service.login(user.getEmail(), user.getPassword());
    }
}