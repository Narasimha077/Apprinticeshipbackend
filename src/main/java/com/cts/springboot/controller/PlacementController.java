package com.cts.springboot.controller;

import com.cts.springboot.dto.PlacementDTO;
import com.cts.springboot.model.Placement;
import com.cts.springboot.service.PlacementService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/placements")
@SecurityRequirement(name = "bearerAuth")
public class PlacementController {

    private final PlacementService placementService;

    public PlacementController(PlacementService placementService) {
        this.placementService = placementService;
    }

    @GetMapping
    public ResponseEntity<List<PlacementDTO>> getAllPlacements() {
        return ResponseEntity.ok(placementService.getAllPlacements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlacementDTO> getPlacementById(@PathVariable Long id) {
        return ResponseEntity.ok(placementService.getPlacementById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<PlacementDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(placementService.getPlacementsByTrainee(traineeId));
    }

    @GetMapping("/employer/{employerId}")
    public ResponseEntity<List<PlacementDTO>> getByEmployer(@PathVariable Long employerId) {
        return ResponseEntity.ok(placementService.getPlacementsByEmployer(employerId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<PlacementDTO>> getByStatus(@PathVariable Placement.PlacementStatus status) {
        return ResponseEntity.ok(placementService.getPlacementsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<PlacementDTO> createPlacement(@RequestBody Placement p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(placementService.createPlacement(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlacementDTO> updatePlacement(@PathVariable Long id, @RequestBody Placement p) {
        return ResponseEntity.ok(placementService.updatePlacement(id, p));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<PlacementDTO> updateStatus(@PathVariable Long id, @RequestParam Placement.PlacementStatus status) {
        return ResponseEntity.ok(placementService.updatePlacementStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlacement(@PathVariable Long id) {
        placementService.deletePlacement(id);
        return ResponseEntity.noContent().build();
    }
}
