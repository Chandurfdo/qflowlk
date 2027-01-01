package com.qflowlk.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.qflowlk.dto.AuthResponse;
import com.qflowlk.dto.LoginRequest;
import com.qflowlk.dto.RegisterRequest;
import com.qflowlk.entity.Role;
import com.qflowlk.entity.User;
import com.qflowlk.repository.UserRepository;
import com.qflowlk.security.JwtService;

import lombok.RequiredArgsConstructor;

// Holds the business logic for creating accounts and logging in
@Service
// Lombok: creates a constructor for the final fields, so Spring injects them
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // Creates a new CITIZEN account and returns a token so the person is logged in straight away
    // @Transactional: if anything fails, nothing is saved
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());

        // Stop duplicate accounts
        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }

        User user = User.builder()
                .fullName(request.fullName().trim())
                .email(email)
                // Save the hashed password, never the real one
                .password(passwordEncoder.encode(request.password()))
                // Everyone who registers here is a citizen. Staff and admins are created by an admin.
                .role(Role.CITIZEN)
                .build();

        userRepository.save(user);
        return toResponse(user);
    }

    // Checks the email and password, then returns a token
    public AuthResponse login(LoginRequest request) {
        String email = normalizeEmail(request.email());

        // We give the same message for a wrong email and a wrong password,
        // so attackers can't find out which emails exist
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        return toResponse(user);
    }

    // Emails are stored in lower case without spaces, so "A@x.com" and "a@x.com" are the same
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }

    // Builds the response that includes the new token
    private AuthResponse toResponse(User user) {
        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getEmail(), user.getFullName(), user.getRole().name());
    }
}