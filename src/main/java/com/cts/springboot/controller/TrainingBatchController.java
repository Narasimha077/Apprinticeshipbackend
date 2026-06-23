package com.cts.springboot.controller;

import com.cts.springboot.dto.TrainingBatchDTO;
import com.cts.springboot.model.TrainingBatch;
import com.cts.springboot.service.TrainingBatchService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/training-batches")
@SecurityRequirement(name = "bearerAuth")
public class TrainingBatchController {

    private final TrainingBatchService trainingBatchService;

    public TrainingBatchController(TrainingBatchService trainingBatchService) {
        this.trainingBatchService = trainingBatchService;
    }

    @GetMapping
    public ResponseEntity<List<TrainingBatchDTO>> getAllBatches() {
        return ResponseEntity.ok(trainingBatchService.getAllBatches());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingBatchDTO> getBatchById(@PathVariable Long id) {
        return ResponseEntity.ok(trainingBatchService.getBatchById(id));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<TrainingBatchDTO>> getBatchesByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(trainingBatchService.getBatchesByCourse(courseId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TrainingBatchDTO>> getBatchesByStatus(@PathVariable TrainingBatch.BatchStatus status) {
        return ResponseEntity.ok(trainingBatchService.getBatchesByStatus(status));
    }

    @PostMapping
    public ResponseEntity<TrainingBatchDTO> createBatch(@RequestBody TrainingBatch b) {
        return ResponseEntity.status(HttpStatus.CREATED).body(trainingBatchService.createBatch(b));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingBatchDTO> updateBatch(@PathVariable Long id, @RequestBody TrainingBatch b) {
        return ResponseEntity.ok(trainingBatchService.updateBatch(id, b));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBatch(@PathVariable Long id) {
        trainingBatchService.deleteBatch(id);
        return ResponseEntity.noContent().build();
    }
}
