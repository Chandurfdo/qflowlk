package com.qflowlk.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// A service is something people queue for, like "Eye Clinic" or "Dental"
@Entity
@Table(name = "service_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceType {

    // Primary key, generated automatically
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Service name, for example "Eye Clinic". It cannot be empty.
    @Column(nullable = false)
    private String name;

    // Letter shown before token numbers, for example "E" gives E-001, E-002
    @Column(nullable = false)
    private String tokenPrefix;

    // Average minutes to serve one person. Used for the wait-time estimate.
    // Starts at 5 and we update it later from real data.
    @Builder.Default
    @Column(nullable = false)
    private Integer avgServiceMinutes = 5;

    // false means this service is closed and takes no new tokens
    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;

    // Many services belong to one branch.
    // This creates a "branch_id" column that links to the branches table.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;
}