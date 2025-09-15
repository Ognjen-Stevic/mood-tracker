package com.metropolitan.moodTracker.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MoodDto {
    private int moodLevel;
    private String description;
}
