package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.dto.DateFilterDto;
import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.service.FilterMoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * FilterMoodController handles filtering mood entries by date.
 *
 * Endpoints:
 * - POST /api/filter : Returns mood entries for the specified date
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/filter")
public class FilterMoodController {
    private final FilterMoodService filterMoodService;

    // POST endpoint to retrieve mood entries filtered by a specific date
    @PostMapping
    public ResponseEntity<?> getMoodsByFilter(@RequestBody DateFilterDto dateFilterDto) {
        List<Mood> moodList = filterMoodService.getMoodsByDateFilter(dateFilterDto.getDateFilter());
        if (moodList.isEmpty())
            return ResponseEntity.status(404).body("No data found");
        return ResponseEntity.ok(moodList);
    }
}
