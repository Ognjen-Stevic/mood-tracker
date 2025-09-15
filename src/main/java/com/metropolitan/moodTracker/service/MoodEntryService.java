package com.metropolitan.moodTracker.service;

import java.time.ZoneId;
import com.metropolitan.moodTracker.dto.MoodDto;
import com.metropolitan.moodTracker.dto.MoodEditDto;
import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.repository.MoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.ZonedDateTime;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MoodEntryService {
    private final MoodRepository moodRepository;
    private static ZoneId APP_ZONE = ZoneId.of("Europe/Belgrade");
    public Mood createNewMood(MoodDto moodDto) {
        Mood mood = new Mood();
        mood.setMoodLevel(moodDto.getMoodLevel());
        mood.setDescription(moodDto.getDescription());
        mood.setDate(new Date());
        mood.setFavorite(false);

        return moodRepository.save(mood);
    }

    public List<Mood> getAllMoods() {
        return moodRepository.findAll();
    }

    public List<Mood> getAllFavoriteMoods() {
        return moodRepository.findByFavorite(true);
    }

    public List<Mood> getMoodsByDateFilter(Date filterDate) {
        LocalDate day = filterDate.toInstant().atZone(APP_ZONE).toLocalDate();
        ZonedDateTime startZdt = day.atStartOfDay(APP_ZONE);
        ZonedDateTime endZdt = day.plusDays(1).atStartOfDay(APP_ZONE).minusNanos(1);

        Date start = Date.from(startZdt.toInstant());
        Date end = Date.from(endZdt.toInstant());
        return moodRepository.findByDateBetweenOrderByDateDesc(start, end);
    }

    public void deleteMood(Long id) {
        moodRepository.deleteById(id);
    }

    public Mood invertFavorite(Long id) {
        Mood mood = moodRepository.getReferenceById(id);
        mood.setFavorite(!mood.isFavorite());
        return moodRepository.save(mood);
    }

    public Mood updateMood(MoodEditDto moodEditDto) {
        Mood mood=moodRepository.getReferenceById(moodEditDto.getId());

        mood.setMoodLevel(moodEditDto.getMoodLevel());
        mood.setDescription(moodEditDto.getDescription());

        return moodRepository.save(mood);
    }
}
