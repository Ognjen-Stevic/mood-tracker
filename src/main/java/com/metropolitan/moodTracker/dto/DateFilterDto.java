package com.metropolitan.moodTracker.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;

/**
 * DTO for sending a date filter in requests.
 * Used to filter mood entries by a specific date.
 */

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class DateFilterDto {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFilter;
}
