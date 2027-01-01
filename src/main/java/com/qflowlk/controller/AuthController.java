package com.qflowlk.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qflowlk.dto.AuthResponse;
import com.qflowlk.dto.LoginRequest;
import com.qflowlk.dto.RegisterRequest;
import com.qflowlk.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// Opens the web URLs for creating an account and logging in
@RestController
// Every URL in this class starts with /api/auth
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // POST /api/auth/register
    // @Valid checks the rules we wrote in RegisterRequest (email format, password length...)
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        // 201 Created means "a new account was made"
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        // 200 OK with the token
        return ResponseEntity.ok(authService.login(request));
    }
}