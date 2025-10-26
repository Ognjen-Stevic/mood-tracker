package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.dto.ReportDto;
import com.metropolitan.moodTracker.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ReportController handles generating mood reports.
 *
 * Endpoints:
 * - GET /api/report/week : Returns the weekly average mood report
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/report")
public class ReportController {
    private final ReportService reportService;

    // GET endpoint to retrieve average moods for
    @GetMapping("/week")
    public ResponseEntity<?> weeklyReport() {
        ReportDto reportDto = reportService.weeklyReport();
        if (reportDto == null)
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(reportDto);
    }
}
