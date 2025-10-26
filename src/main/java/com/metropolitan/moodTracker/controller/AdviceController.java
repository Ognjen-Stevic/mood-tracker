package com.metropolitan.moodTracker.controller;

import com.metropolitan.moodTracker.dto.AdviceDto;
import com.metropolitan.moodTracker.service.AdviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AdviceController handles requests related to mood advice.
 *
 * Endpoints:
 * - GET /api/advice/random : Returns a random advice wrapped in AdviceDto
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/advice")
public class AdviceController {
    private final AdviceService adviceService;

    // GET endpoint to get a random advice
    @GetMapping("/random")
    public ResponseEntity<?> getRandomAdvice() {
        AdviceDto adviceDto = new AdviceDto();
        adviceDto.setAdvice(adviceService.getRandomAdvice().getDescription());
        return ResponseEntity.ok(adviceDto);
    }
}
