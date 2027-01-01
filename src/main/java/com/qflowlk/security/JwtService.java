package com.qflowlk.security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.qflowlk.entity.User;

import lombok.RequiredArgsConstructor;

// Creates login tokens (JWT) for users
@Service
// Lombok: creates a constructor for the "final" field below, so Spring can inject it
@RequiredArgsConstructor
public class JwtService {

    // The encoder we defined in JwtConfig
    private final JwtEncoder jwtEncoder;

    // How many minutes a token stays valid (from application.properties)
    @Value("${app.jwt.expiration-minutes}")
    private long expirationMinutes;

    // Builds and signs a token for the given user
    public String generateToken(User user) {
        Instant now = Instant.now();

        // The "claims" are the facts stored inside the token
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(user.getEmail())                                   // who the token belongs to
                .issuedAt(now)                                              // when it was created
                .expiresAt(now.plus(expirationMinutes, ChronoUnit.MINUTES)) // when it stops working
                .claim("userId", user.getId())                              // extra info: user id
                .claim("role", user.getRole().name())                       // extra info: CITIZEN, STAFF or ADMIN
                .build();

        // The header says which signing method we use
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        // Sign the token and return it as text
        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}