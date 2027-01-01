package com.qflowlk.dto;

// What we send back after a successful register or login
public record AuthResponse(

        // The login token. The client sends it with every later request.
        String token,

        String email,
        String fullName,

        // CITIZEN, STAFF or ADMIN
        String role
) {
}