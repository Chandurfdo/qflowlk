package com.qflowlk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qflowlk.entity.Token;

// Ready-made methods for tokens.
// We will add the queue queries (next token, position, wait time) in a later step.
public interface TokenRepository extends JpaRepository<Token, Long> {
}