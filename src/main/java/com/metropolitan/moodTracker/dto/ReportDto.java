package com.metropolitan.moodTracker.dto;

import lombok.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * DTO for returning a weekly mood report.
 * reportMap contains date labels as keys and average mood levels as values.
 */

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ReportDto {
    private Map<String, Double> reportMap = new LinkedHashMap<>();
}
