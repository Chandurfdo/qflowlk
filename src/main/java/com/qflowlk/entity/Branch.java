package com.qflowlk.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Makes this class a database table
@Entity
// The table will be named "branches"
@Table(name = "branches")
// Lombok: creates getters and setters for all fields
@Getter
@Setter
// Lombok: creates an empty constructor (JPA needs this)
@NoArgsConstructor
// Lombok: creates a constructor that takes every field
@AllArgsConstructor
// Lombok: lets us build objects like Branch.builder().name("...").build()
@Builder
public class Branch {

    // Primary key: the unique number of each branch
    @Id
    // The database gives the next number automatically (1, 2, 3...)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Branch name, for example "Panadura Hospital". It cannot be empty.
    @Column(nullable = false)
    private String name;

    // Street address (optional)
    private String address;

    // City (optional)
    private String city;
}