package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.dto.ReportDto;
import com.metropolitan.moodTracker.model.Mood;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Generates a weekly report of average mood levels for the last 7 days.
 *
 * For each of the last 7 days:
 * - Retrieves all mood entries for that day.
 * - Returns null if any day has no mood entries (graph cannot display incomplete data).
 * - Calculates the average mood for the day.
 * - Adds the formatted date and average mood to the report DTO.
 *
 * @return a ReportDto mapping dates (formatted as "dd.MM.") to average mood levels,
 *         or null if data is missing for any day
 */

@Service
@RequiredArgsConstructor
public class ReportService {
    private final FilterMoodService filterMoodService;

    // Method used to return last 7 days of average mood
    public ReportDto weeklyReport() {
        ReportDto reportDto = new ReportDto();

        for (int i = 0; i < 7; i++) {
            LocalDate day = LocalDate.now().minusDays(i);
            List<Mood> moods = filterMoodService.getMoodsByDateFilter(day);

            // If there's no data we can't display data to graph
            if (moods.isEmpty()) return null;

            // Average mood score
            double sum = 0;
            for (Mood m : moods)
                sum += m.getMoodLevel();
            double avg = sum / moods.size();

            // Add data to the dto
            reportDto.getReportMap().put(formatLocalDate(day), avg);
        }
        return reportDto;
    }

    private static String formatLocalDate(LocalDate date) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.");
        return date.format(fmt);
    }
}
