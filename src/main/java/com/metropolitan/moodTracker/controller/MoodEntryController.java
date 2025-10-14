package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.dto.MoodDto;
import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.service.MoodEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * MoodEntryController handles CRUD operations for mood entries.
 * <p>
 * Endpoints:
 * - POST /api/mood : Create a new mood entry
 * - GET /api/mood : Retrieve all mood entries
 * - GET /api/mood/:id : Retrieve mood by ID
 * - DELETE /api/mood : Delete a mood entry by ID
 * - PATCH /api/mood/:id : Update an existing mood entry
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mood")
public class MoodEntryController {
    private final MoodEntryService moodEntryService;

    // POST endpoint to create a new mood entry
    @PostMapping
    public ResponseEntity<Mood> createNewMood(@RequestBody MoodDto entryDto) {
        Mood mood = moodEntryService.createNewMood(entryDto);
        return ResponseEntity.ok(mood);
    }

    // GET endpoint to retrieve all mood entries
    @GetMapping
    public ResponseEntity<?> getAllMoods() {
        List<Mood> moodList = moodEntryService.getAllMoods();
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }

    // GET endpoint to retrieve get mood ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getMoodById(@PathVariable Long id) {
        Mood mood = moodEntryService.getMoodById(id);
        return ResponseEntity.ok(mood);
    }

    // DELETE endpoint to remove a mood entry by its ID
    @DeleteMapping
    public ResponseEntity<String> deleteMood(@RequestBody Long id) {
        moodEntryService.deleteMood(id);
        return ResponseEntity.ok(id + " id deleted");
    }

    // PATCH endpoint to update an existing mood entry
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateMood(@PathVariable Long id, @RequestBody MoodDto moodDto) {
        Mood mood = moodEntryService.updateMood(id, moodDto);
        return ResponseEntity.ok(mood);
    }
}
