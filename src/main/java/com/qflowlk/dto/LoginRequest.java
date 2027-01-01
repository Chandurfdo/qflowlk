package com.qflowlk.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// The data a person sends to log in
public record LoginRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Email is not valid")
        String email,

        @NotBlank(message = "Password is required")
        String password
) {
}