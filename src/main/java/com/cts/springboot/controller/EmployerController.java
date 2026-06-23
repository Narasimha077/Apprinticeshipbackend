package com.cts.springboot.controller;

import com.cts.springboot.dto.EmployerDTO;
import com.cts.springboot.model.Employer;
import com.cts.springboot.service.EmployerService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employers")
@SecurityRequirement(name = "bearerAuth")
public class EmployerController {

    private final EmployerService employerService;

    public EmployerController(EmployerService employerService) {
        this.employerService = employerService;
    }

    @GetMapping
    public ResponseEntity<List<EmployerDTO>> getAllEmployers() {
        return ResponseEntity.ok(employerService.getAllEmployers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerDTO> getEmployerById(@PathVariable Long id) {
        return ResponseEntity.ok(employerService.getEmployerById(id));
    }

    @GetMapping("/sector/{sector}")
    public ResponseEntity<List<EmployerDTO>> getBySector(@PathVariable String sector) {
        return ResponseEntity.ok(employerService.getEmployersBySector(sector));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<EmployerDTO>> getByStatus(@PathVariable Employer.EmployerStatus status) {
        return ResponseEntity.ok(employerService.getEmployersByStatus(status));
    }

    @PostMapping
    public ResponseEntity<EmployerDTO> createEmployer(@RequestBody Employer e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employerService.createEmployer(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerDTO> updateEmployer(@PathVariable Long id, @RequestBody Employer e) {
        return ResponseEntity.ok(employerService.updateEmployer(id, e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable Long id) {
        employerService.deleteEmployer(id);
        return ResponseEntity.noContent().build();
    }
}
