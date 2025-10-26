package com.metropolitan.moodTracker.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity class representing an advice entry in the database.
 *
 * Fields:
 * - id: auto-generated primary key
 * - description: text of the advice, maximum length 500 characters
 *
 * Annotations:
 * - @Entity: marks this class as a JPA entity
 * - @Table(name = "advices"): maps to the "advices" table
 * - Lombok annotations: @Setter, @Getter, @ToString, @AllArgsConstructor, @NoArgsConstructor
 */

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "advices")
public class Advice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 500)
    private String description;
}
