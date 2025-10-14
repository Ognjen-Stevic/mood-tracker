package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.service.FavoriteMoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * FavoriteMoodController handles operations related to favorite mood entries.
 *
 * Endpoints:
 * - GET /api/favorite : Retrieves all favorite moods
 * - PATCH /api/favorite : Toggles the favorite status of a mood entry by ID
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/favorite")
public class FavoriteMoodController {
    private final FavoriteMoodService favoriteMoodService;

    // GET endpoint to retrieve all favorite mood entries
    @GetMapping
    public ResponseEntity<?> getAllFavoriteMoods() {
        List<Mood> moodList = favoriteMoodService.getAllFavoriteMoods();
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }

    // PATCH endpoint to toggle the favorite status of a mood entry by ID
    @PatchMapping
    public ResponseEntity<?> invertFavorite(@RequestBody Long id) {
        Mood mood = favoriteMoodService.invertFavorite(id);
        return ResponseEntity.ok(mood);
    }
}
