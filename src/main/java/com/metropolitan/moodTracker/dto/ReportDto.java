package com.metropolitan.moodTracker.dto;

import lombok.*;

import java.util.LinkedHashMap;
import java.util.Map;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ReportDto {
    private Map<String, Double> reportMap = new LinkedHashMap<>();
}
