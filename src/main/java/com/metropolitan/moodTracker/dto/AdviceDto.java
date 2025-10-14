package com.metropolitan.moodTracker.dto;

import lombok.*;

/**
 * Data Transfer Object (DTO) for returning a single advice string from the API.
 *
 * This class is used to wrap advice text in a structured object, which allows
 * for consistent JSON responses and easier extensibility in the future.
 *
 * Fields:
 * - advice: the advice message as a String.
 */

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AdviceDto {
    private String advice;
}
