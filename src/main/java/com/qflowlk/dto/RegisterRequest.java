package com.qflowlk.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// The data a person sends to create an account.
// A "record" is a short way to write a class that only holds data.
public record RegisterRequest(

        // Full name must not be empty
        @NotBlank(message = "Full name is required")
        String fullName,

        // Must look like a real email address
        @NotBlank(message = "Email is required")
        @Email(message = "Email is not valid")
        String email,

        // At least 8 characters
        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password
) {
}