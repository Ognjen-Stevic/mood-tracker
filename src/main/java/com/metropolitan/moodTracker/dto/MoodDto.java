package com.metropolitan.moodTracker.dto;

import lombok.*;

/**
 * DTO for creating a new mood entry.
 * Contains the mood level (1-5) and an optional description.
 */

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MoodDto {
    private int moodLevel;
    private String description;
}
