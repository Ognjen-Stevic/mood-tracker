package com.metropolitan.moodTracker.service;


import com.metropolitan.moodTracker.dto.MoodDto;
import com.metropolitan.moodTracker.model.Mood;
import com.metropolitan.moodTracker.repository.MoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

/**
 * Service class responsible for CRUD operations on mood entries.
 * <p>
 * Responsibilities:
 * - Create, read, update, and delete mood entries.
 * - Acts as an intermediary between MoodRepository and controllers.
 */

@Service
@RequiredArgsConstructor
public class MoodEntryService {
    private final MoodRepository moodRepository;

    // Creates a new mood entry using the provided MoodDto
    public Mood createNewMood(MoodDto moodDto) {
        Mood mood = new Mood();
        mood.setMoodLevel(moodDto.getMoodLevel());
        mood.setDescription(moodDto.getDescription());

        return moodRepository.save(mood);
    }

    // Retrieves all mood entries from the repository
    public List<Mood> getAllMoods() {
        return moodRepository.findAll();
    }

    // Retrieve mood by id
    public Mood getMoodById(Long id) {
        return moodRepository.getById(id);
    }

    // Deletes a mood entry by its ID
    public void deleteMood(Long id) {
        moodRepository.deleteById(id);
    }

    // Updates an existing mood entry using the provided MoodEditDto
    public Mood updateMood(Long id, MoodDto moodDto) {
        Mood mood = moodRepository.getReferenceById(id);
        mood.setMoodLevel(moodDto.getMoodLevel());
        mood.setDescription(moodDto.getDescription());

        return moodRepository.save(mood);
    }
}
