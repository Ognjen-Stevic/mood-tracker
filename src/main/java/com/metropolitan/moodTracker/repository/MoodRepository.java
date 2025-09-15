package com.metropolitan.moodTracker.repository;

import com.metropolitan.moodTracker.model.Mood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MoodRepository extends JpaRepository<Mood, Long> {
    List<Mood> findByFavorite(boolean favorite);
    List<Mood> findByDateBetweenOrderByDateDesc(Date from, Date to);

}
