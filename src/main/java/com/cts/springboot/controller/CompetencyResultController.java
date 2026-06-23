package com.cts.springboot.controller;

import com.cts.springboot.dto.CompetencyResultDTO;
import com.cts.springboot.model.CompetencyResult;
import com.cts.springboot.service.CompetencyResultService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/competency-results")
@SecurityRequirement(name = "bearerAuth")
public class CompetencyResultController {

    private final CompetencyResultService competencyResultService;

    public CompetencyResultController(CompetencyResultService competencyResultService) {
        this.competencyResultService = competencyResultService;
    }

    @GetMapping
    public ResponseEntity<List<CompetencyResultDTO>> getAllResults() {
        return ResponseEntity.ok(competencyResultService.getAllResults());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompetencyResultDTO> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(competencyResultService.getResultById(id));
    }

    @GetMapping("/test/{testId}")
    public ResponseEntity<List<CompetencyResultDTO>> getByTest(@PathVariable Long testId) {
        return ResponseEntity.ok(competencyResultService.getResultsByTest(testId));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<CompetencyResultDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(competencyResultService.getResultsByTrainee(traineeId));
    }

    @GetMapping("/unit/{unitId}")
    public ResponseEntity<List<CompetencyResultDTO>> getByUnit(@PathVariable Long unitId) {
        return ResponseEntity.ok(competencyResultService.getResultsByUnit(unitId));
    }

    @GetMapping("/outcome/{outcome}")
    public ResponseEntity<List<CompetencyResultDTO>> getByOutcome(@PathVariable CompetencyResult.Outcome outcome) {
        return ResponseEntity.ok(competencyResultService.getResultsByOutcome(outcome));
    }

    @PostMapping
    public ResponseEntity<CompetencyResultDTO> createResult(@RequestBody CompetencyResult r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(competencyResultService.createResult(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompetencyResultDTO> updateResult(@PathVariable Long id, @RequestBody CompetencyResult r) {
        return ResponseEntity.ok(competencyResultService.updateResult(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResult(@PathVariable Long id) {
        competencyResultService.deleteResult(id);
        return ResponseEntity.noContent().build();
    }
}
