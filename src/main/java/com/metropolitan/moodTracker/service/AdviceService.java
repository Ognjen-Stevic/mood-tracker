package com.metropolitan.moodTracker.service;

import com.metropolitan.moodTracker.model.Advice;
import com.metropolitan.moodTracker.repository.AdviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@RequiredArgsConstructor
@Service
public class AdviceService {
    private final AdviceRepository adviceRepository;

    public Advice getRandomAdvice() {
        long total = adviceRepository.count();
        Random random = new Random();
        int randomId = random.nextInt((int) (total - 2)) + 1;

        return adviceRepository.getReferenceById((long) randomId);
    }
}
