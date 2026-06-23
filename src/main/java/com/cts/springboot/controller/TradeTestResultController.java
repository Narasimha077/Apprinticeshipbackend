package com.cts.springboot.controller;

import com.cts.springboot.dto.TradeTestResultDTO;
import com.cts.springboot.model.TradeTestResult;
import com.cts.springboot.service.TradeTestResultService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/test-results")
@SecurityRequirement(name = "bearerAuth")
public class TradeTestResultController {

    private final TradeTestResultService tradeTestResultService;

    public TradeTestResultController(TradeTestResultService tradeTestResultService) {
        this.tradeTestResultService = tradeTestResultService;
    }

    @GetMapping
    public ResponseEntity<List<TradeTestResultDTO>> getAllResults() {
        return ResponseEntity.ok(tradeTestResultService.getAllResults());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeTestResultDTO> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(tradeTestResultService.getResultById(id));
    }

    @GetMapping("/test/{testId}")
    public ResponseEntity<List<TradeTestResultDTO>> getByTest(@PathVariable Long testId) {
        return ResponseEntity.ok(tradeTestResultService.getResultsByTest(testId));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<TradeTestResultDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(tradeTestResultService.getResultsByTrainee(traineeId));
    }

    @GetMapping("/outcome/{outcome}")
    public ResponseEntity<List<TradeTestResultDTO>> getByOutcome(@PathVariable TradeTestResult.OverallOutcome outcome) {
        return ResponseEntity.ok(tradeTestResultService.getResultsByOutcome(outcome));
    }

    @GetMapping("/reassessment-required")
    public ResponseEntity<List<TradeTestResultDTO>> getReassessmentRequired() {
        return ResponseEntity.ok(tradeTestResultService.getReassessmentRequired());
    }

    @PostMapping
    public ResponseEntity<TradeTestResultDTO> createResult(@RequestBody TradeTestResult r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tradeTestResultService.createResult(r));
    }

    @PutMapping("/{id}/publish")
    public ResponseEntity<TradeTestResultDTO> publishResult(@PathVariable Long id) {
        return ResponseEntity.ok(tradeTestResultService.publishResult(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeTestResultDTO> updateResult(@PathVariable Long id, @RequestBody TradeTestResult r) {
        return ResponseEntity.ok(tradeTestResultService.updateResult(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResult(@PathVariable Long id) {
        tradeTestResultService.deleteResult(id);
        return ResponseEntity.noContent().build();
    }
}
