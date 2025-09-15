package com.metropolitan.moodTracker.repository;

import com.metropolitan.moodTracker.model.Advice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdviceRepository extends JpaRepository<Advice, Long> {
}
