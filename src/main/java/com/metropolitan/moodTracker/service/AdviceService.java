package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.model.Advice;
import com.metropolitan.moodTracker.repository.AdviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

/**
 * Service class responsible for handling business logic related to mood advice.
 *
 * Responsibilities:
 * - Fetch random advice from the database.
 * - Acts as an intermediary between the AdviceRepository and the controllers.
 * - Encapsulates business rules for advice retrieval.
 */

@RequiredArgsConstructor
@Service
public class AdviceService {
    private final AdviceRepository adviceRepository;

    // Retrieves a random advice entry from the repository
    public Advice getRandomAdvice() {
        long total = adviceRepository.count();
        Random random = new Random();
        int randomId = random.nextInt((int) (total - 2)) + 1;

        return adviceRepository.getReferenceById((long) randomId);
    }
}
