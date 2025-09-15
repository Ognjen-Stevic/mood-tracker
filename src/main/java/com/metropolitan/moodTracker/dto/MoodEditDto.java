package com.metropolitan.moodTracker.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MoodEditDto{
    private Long id;
    private int moodLevel;
    private String description;

}
