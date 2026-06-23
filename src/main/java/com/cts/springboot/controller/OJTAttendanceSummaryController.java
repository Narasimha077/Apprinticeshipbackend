package com.cts.springboot.controller;

import com.cts.springboot.dto.OJTAttendanceSummaryDTO;
import com.cts.springboot.model.OJTAttendanceSummary;
import com.cts.springboot.service.OJTAttendanceSummaryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance-summaries")
@SecurityRequirement(name = "bearerAuth")
public class OJTAttendanceSummaryController {

    private final OJTAttendanceSummaryService summaryService;

    public OJTAttendanceSummaryController(OJTAttendanceSummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @GetMapping
    public ResponseEntity<List<OJTAttendanceSummaryDTO>> getAllSummaries() {
        return ResponseEntity.ok(summaryService.getAllSummaries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OJTAttendanceSummaryDTO> getSummaryById(@PathVariable Long id) {
        return ResponseEntity.ok(summaryService.getSummaryById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<OJTAttendanceSummaryDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(summaryService.getSummariesByTrainee(traineeId));
    }

    @GetMapping("/placement/{placementId}")
    public ResponseEntity<List<OJTAttendanceSummaryDTO>> getByPlacement(@PathVariable Long placementId) {
        return ResponseEntity.ok(summaryService.getSummariesByPlacement(placementId));
    }

    @GetMapping("/month")
    public ResponseEntity<List<OJTAttendanceSummaryDTO>> getByMonth(
            @RequestParam Integer month, @RequestParam Integer year) {
        return ResponseEntity.ok(summaryService.getSummariesByMonthAndYear(month, year));
    }

    @GetMapping("/eligible")
    public ResponseEntity<List<OJTAttendanceSummaryDTO>> getEligible() {
        return ResponseEntity.ok(summaryService.getStipendEligibleSummaries());
    }

    @PostMapping
    public ResponseEntity<OJTAttendanceSummaryDTO> createSummary(@RequestBody OJTAttendanceSummary s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(summaryService.createSummary(s));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<OJTAttendanceSummaryDTO> approveSummary(@PathVariable Long id) {
        return ResponseEntity.ok(summaryService.approveSummary(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OJTAttendanceSummaryDTO> updateSummary(@PathVariable Long id, @RequestBody OJTAttendanceSummary s) {
        return ResponseEntity.ok(summaryService.updateSummary(id, s));
    }
}
