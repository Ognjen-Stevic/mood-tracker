package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.repository.MoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class responsible for handling business logic related to favorite moods.
 *
 * Responsibilities:
 * - Retrieve all mood entries marked as favorite.
 * - Toggle the favorite status of a mood entry.
 * - Acts as an intermediary between the MoodRepository and controllers for favorite-related operations.
 */

@Service
@RequiredArgsConstructor
public class FavoriteMoodService {
    private final MoodRepository moodRepository;

    // Toggles the favorite status of a mood entry by its ID
    public Mood invertFavorite(Long id) {
        Mood mood = moodRepository.getReferenceById(id);
        mood.setFavorite(!mood.isFavorite());
        return moodRepository.save(mood);
    }

    // Retrieves all mood entries that are marked as favorite
    public List<Mood> getAllFavoriteMoods() {
        return moodRepository.findByFavorite(true);
    }
}
