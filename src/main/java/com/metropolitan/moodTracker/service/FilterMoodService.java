package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.repository.MoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;

/**
 * Service class responsible for filtering mood entries by date.
 *
 * Responsibilities:
 * - Retrieves mood entries for a specific date from the repository.
 * - Returns entries in descending order by date.
 */

@Service
@RequiredArgsConstructor
public class FilterMoodService {
    private final MoodRepository moodRepository;

    // Retrieves mood entries within the specified day
    public List<Mood> getMoodsByDateFilter(LocalDate filterDate) {
        LocalDate end = filterDate.plusDays(1);
        return moodRepository.findByDateBetweenOrderByDateDesc(filterDate, end);
    }
}
