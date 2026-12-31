package com.example.todo_backend.controllers;

import com.example.todo_backend.models.LoginRequest;
import com.example.todo_backend.models.LoginResponse;
import com.example.todo_backend.models.User;
import com.example.todo_backend.repos.UserRepository;
import com.example.todo_backend.utility.JwtService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


// may need to update to put some functionality into service class
@RestController
public class AuthController {
    private UserRepository userRepository;
    private JwtService jwtService;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public AuthController(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }
    
    // POST endpoint for api/auth/login
    @PostMapping("/api/auth/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername()) // Find by username
            .filter(u -> request.getPassword() != null && passwordEncoder.matches(request.getPassword(), u.getPassword()))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        LoginResponse response = new LoginResponse();
        response.setToken(jwtService.createToken(user.getUserID()));
        response.setUsername(user.getUsername());

        return response;
    }



    
}
