package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.dto.DateFilterDto;
import com.metropolitan.moodTracker.dto.MoodDto;
import com.metropolitan.moodTracker.dto.MoodEditDto;
import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.service.MoodEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/entry")
public class MoodEntryController {
    private final MoodEntryService moodEntryService;

    @PostMapping
    public ResponseEntity<Mood> entryData(@RequestBody MoodDto entryDto) {
        Mood mood = moodEntryService.createNewMood(entryDto);
        return ResponseEntity.ok(mood);
    }

    @GetMapping
    public ResponseEntity<?> getAllMoods() {
        List<Mood> moodList = moodEntryService.getAllMoods();
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }

    @PostMapping("/filter")
    public ResponseEntity<?> getMoodsByFilter(@RequestBody DateFilterDto dateFilterDto) {
        List<Mood> moodList = moodEntryService.getMoodsByDateFilter(dateFilterDto.getDateFilter());
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }

    @GetMapping("/favorite")
    public ResponseEntity<?> getAllFavoriteMoods() {
        List<Mood> moodList = moodEntryService.getAllFavoriteMoods();
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteMood(@RequestBody Long id) {
        moodEntryService.deleteMood(id);
        return ResponseEntity.ok(id + " id deleted");
    }

    @PatchMapping("/favorite")
    public ResponseEntity<?> invertFavorite(@RequestBody Long id) {
        Mood mood = moodEntryService.invertFavorite(id);
        return ResponseEntity.ok(mood);
    }

    @PatchMapping
    public ResponseEntity<?> updateMood(@RequestBody MoodEditDto moodEditDto) {
        Mood mood = moodEntryService.updateMood(moodEditDto);
        return ResponseEntity.ok(mood);
    }
}
