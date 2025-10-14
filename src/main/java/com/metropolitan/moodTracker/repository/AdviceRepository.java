package com.metropolitan.moodTracker.repository;

import com.metropolitan.moodTracker.model.Advice;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing Advice entities from the database.
 * Extends JpaRepository to provide standard CRUD operations.
 */

public interface AdviceRepository extends JpaRepository<Advice, Long> {
}
