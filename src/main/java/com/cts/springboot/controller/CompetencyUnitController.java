package com.cts.springboot.controller;

import com.cts.springboot.dto.CompetencyUnitDTO;
import com.cts.springboot.model.CompetencyUnit;
import com.cts.springboot.service.CompetencyUnitService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/competency-units")
@SecurityRequirement(name = "bearerAuth")
public class CompetencyUnitController {

    private final CompetencyUnitService competencyUnitService;

    public CompetencyUnitController(CompetencyUnitService competencyUnitService) {
        this.competencyUnitService = competencyUnitService;
    }

    @GetMapping
    public ResponseEntity<List<CompetencyUnitDTO>> getAllUnits() {
        return ResponseEntity.ok(competencyUnitService.getAllUnits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompetencyUnitDTO> getUnitById(@PathVariable Long id) {
        return ResponseEntity.ok(competencyUnitService.getUnitById(id));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CompetencyUnitDTO>> getUnitsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(competencyUnitService.getUnitsByCourse(courseId));
    }

    @GetMapping("/method/{method}")
    public ResponseEntity<List<CompetencyUnitDTO>> getUnitsByMethod(@PathVariable CompetencyUnit.AssessmentMethod method) {
        return ResponseEntity.ok(competencyUnitService.getUnitsByAssessmentMethod(method));
    }

    @PostMapping
    public ResponseEntity<CompetencyUnitDTO> createUnit(@RequestBody CompetencyUnit u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(competencyUnitService.createUnit(u));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompetencyUnitDTO> updateUnit(@PathVariable Long id, @RequestBody CompetencyUnit u) {
        return ResponseEntity.ok(competencyUnitService.updateUnit(id, u));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        competencyUnitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }
}
