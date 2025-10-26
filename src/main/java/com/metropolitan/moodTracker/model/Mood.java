package com.metropolitan.moodTracker.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Entity class representing a mood entry in the database.
 *
 * Fields:
 * - id: auto-generated primary key
 * - moodLevel: mood level (e.g., 1-5), cannot be null
 * - description: optional description, maximum length 500 characters
 * - favorite: boolean indicating if the entry is marked as favorite, cannot be null
 * - date: date of the mood entry, defaults to current date if not set
 *
 * Annotations:
 * - @Entity: marks this class as a JPA entity
 * - @Table(name = "moods"): maps to the "moods" table
 * - @PrePersist: ensures the date is set to current date if not provided before saving
 * - Lombok annotations: @Setter, @Getter, @ToString, @AllArgsConstructor, @NoArgsConstructor
 */

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "moods")
public class Mood {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int moodLevel;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean favorite;

    @Column(nullable = false)
    private LocalDate date;

    @PrePersist
    void prePersist() {
        if (date == null) date = LocalDate.now();
    }
}
