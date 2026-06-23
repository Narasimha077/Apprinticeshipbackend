package com.cts.springboot.controller;

import com.cts.springboot.dto.ApprenticeshipVacancyDTO;
import com.cts.springboot.model.ApprenticeshipVacancy;
import com.cts.springboot.service.ApprenticeshipVacancyService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vacancies")
@SecurityRequirement(name = "bearerAuth")
public class ApprenticeshipVacancyController {

    private final ApprenticeshipVacancyService vacancyService;

    public ApprenticeshipVacancyController(ApprenticeshipVacancyService vacancyService) {
        this.vacancyService = vacancyService;
    }

    @GetMapping
    public ResponseEntity<List<ApprenticeshipVacancyDTO>> getAllVacancies() {
        return ResponseEntity.ok(vacancyService.getAllVacancies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApprenticeshipVacancyDTO> getVacancyById(@PathVariable Long id) {
        return ResponseEntity.ok(vacancyService.getVacancyById(id));
    }

    @GetMapping("/employer/{employerId}")
    public ResponseEntity<List<ApprenticeshipVacancyDTO>> getByEmployer(@PathVariable Long employerId) {
        return ResponseEntity.ok(vacancyService.getVacanciesByEmployer(employerId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ApprenticeshipVacancyDTO>> getByStatus(@PathVariable ApprenticeshipVacancy.VacancyStatus status) {
        return ResponseEntity.ok(vacancyService.getVacanciesByStatus(status));
    }

    @GetMapping("/trade/{trade}")
    public ResponseEntity<List<ApprenticeshipVacancyDTO>> getByTrade(@PathVariable String trade) {
        return ResponseEntity.ok(vacancyService.getVacanciesByTrade(trade));
    }

    @PostMapping
    public ResponseEntity<ApprenticeshipVacancyDTO> createVacancy(@RequestBody ApprenticeshipVacancy v) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vacancyService.createVacancy(v));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApprenticeshipVacancyDTO> updateVacancy(@PathVariable Long id, @RequestBody ApprenticeshipVacancy v) {
        return ResponseEntity.ok(vacancyService.updateVacancy(id, v));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Long id) {
        vacancyService.deleteVacancy(id);
        return ResponseEntity.noContent().build();
    }
}
