package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.dto.ReportDto;
import com.metropolitan.moodTracker.model.Mood;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ReportService {
    private final MoodEntryService moodEntryService;

    public ReportDto weeklyReport() {
        LocalDate dateNow = LocalDate.now();
        ReportDto reportDto = new ReportDto();

        for (int i = 0 + 3; i < 7 + 3; i++) {
            // Convert LocalDate to Date (with minus i)
            Date dateToGet = convertLocalDateToDate(dateNow.minusDays(i));
            List<Mood> moods = moodEntryService.getMoodsByDateFilter(dateToGet);

            // If there's no data we can't display data to graph
            if (moods.isEmpty()) return null;

            // Average mood score
            double sum = 0;
            for (Mood m : moods)
                sum += m.getMoodLevel();

            // Add data to the dto
            reportDto.getReportMap().put(dateToDayAndMonth(moods.get(0).getDate()), sum / moods.size());
        }
        return reportDto;
    }

    private static String dateToDayAndMonth(Date date) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.");
        String formatted = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
                .format(fmt);
        return formatted;
    }

    private static Date convertLocalDateToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
