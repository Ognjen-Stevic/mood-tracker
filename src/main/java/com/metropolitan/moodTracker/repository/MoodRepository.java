package com.metropolitan.moodTracker.repository;

import com.metropolitan.moodTracker.model.Mood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for accessing Mood entities from the database.
 * Extends JpaRepository to provide standard CRUD operations.
 *
 * Custom queries:
 * - findByFavorite(boolean favorite): retrieves all mood entries marked as favorite.
 * - findByDateBetweenOrderByDateDesc(LocalDate from, LocalDate to): retrieves mood entries within a date range, ordered descending by date.
 */

@Repository
public interface MoodRepository extends JpaRepository<Mood, Long> {
    List<Mood> findByFavorite(boolean favorite);
    List<Mood> findByDateBetweenOrderByDateDesc(LocalDate from, LocalDate to);
}
