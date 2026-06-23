package com.cts.springboot.controller;

import com.cts.springboot.dto.TraineeDTO;
import com.cts.springboot.model.Trainee;
import com.cts.springboot.service.TraineeService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trainees")
@SecurityRequirement(name = "bearerAuth")
public class TraineeController {

    private final TraineeService traineeService;

    public TraineeController(TraineeService traineeService) {
        this.traineeService = traineeService;
    }

    @GetMapping
    public ResponseEntity<List<TraineeDTO>> getAllTrainees() {
        return ResponseEntity.ok(traineeService.getAllTrainees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TraineeDTO> getTraineeById(@PathVariable Long id) {
        return ResponseEntity.ok(traineeService.getTraineeById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TraineeDTO>> getByStatus(@PathVariable Trainee.TraineeStatus status) {
        return ResponseEntity.ok(traineeService.getTraineesByStatus(status));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<TraineeDTO> getByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(traineeService.getTraineeByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<TraineeDTO> createTrainee(@RequestBody Trainee t) {
        return ResponseEntity.status(HttpStatus.CREATED).body(traineeService.createTrainee(t));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TraineeDTO> updateTrainee(@PathVariable Long id, @RequestBody Trainee t) {
        return ResponseEntity.ok(traineeService.updateTrainee(id, t));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrainee(@PathVariable Long id) {
        traineeService.deleteTrainee(id);
        return ResponseEntity.noContent().build();
    }
}
