package com.qflowlk.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qflowlk.entity.User;

// Gives us ready-made methods to save, find and delete users.
// <User, Long> means: it works with the User entity, and the id type is Long.
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring builds the query from the method name: finds a user by email.
    // Optional means "may or may not exist".
    Optional<User> findByEmail(String email);

    // Returns true if an account with this email already exists (used at sign-up).
    boolean existsByEmail(String email);
}