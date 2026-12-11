package com.example.myfirstapp.services;

import com.example.myfirstapp.dtos.LoginResponse;
import com.example.myfirstapp.models.test.User;
import com.example.myfirstapp.repositories.test.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    final
    UserRepository repo;

    final
    PasswordEncoder encoder;

    final
    JwtService jwt;

    public AuthService(UserRepository repo, PasswordEncoder encoder, JwtService jwt) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public LoginResponse login(String email, String password) {
        User user = repo.findByEmail(email)
                .orElseThrow();

        if (encoder.matches(password, user.getPassword())) {
            String token = jwt.generateToken(email);
            return new LoginResponse(
                    "Login successful",
                    token,
                    user.getEmail()
            );
        }

        throw new RuntimeException("Invalid login");
    }
}