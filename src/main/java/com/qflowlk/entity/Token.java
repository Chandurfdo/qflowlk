package com.qflowlk.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// One token = one person's place in a queue for one service on one day
@Entity
@Table(
    name = "tokens",
    // Safety net: the same service cannot give the same number twice on the same day.
    // Even if two people click at the same moment, the database refuses duplicates.
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"service_type_id", "token_date", "token_number"}
    )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Token {

    // Primary key, generated automatically
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which service this token is for (for example "Eye Clinic")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_type_id", nullable = false)
    private ServiceType serviceType;

    // Who took the token. Can be empty if staff create a token for a walk-in.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "citizen_id")
    private User citizen;

    // The number shown to the person: 1, 2, 3... Restarts each day for each service.
    @Column(name = "token_number", nullable = false)
    private Integer tokenNumber;

    // The day this token belongs to
    @Column(name = "token_date", nullable = false)
    private LocalDate tokenDate;

    // Current state: WAITING, CALLED, SERVING and so on. Saved as text.
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TokenStatus status = TokenStatus.WAITING;

    // NORMAL, ELDERLY, PREGNANT or EMERGENCY. Higher priority is served first.
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority = Priority.NORMAL;

    // When the token was taken
    private LocalDateTime createdAt;

    // When staff called this person (used for the 2-minute no-show timer)
    private LocalDateTime calledAt;

    // When serving started and finished (used to work out average service time)
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    // Runs automatically just before the first save: fills in the day and time
    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        if (tokenDate == null) {
            tokenDate = LocalDate.now();
        }
    }
}