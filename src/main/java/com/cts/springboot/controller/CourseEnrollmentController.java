package com.cts.springboot.controller;

import com.cts.springboot.dto.CourseEnrollmentDTO;
import com.cts.springboot.model.CourseEnrollment;
import com.cts.springboot.service.CourseEnrollmentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@SecurityRequirement(name = "bearerAuth")
public class CourseEnrollmentController {

    private final CourseEnrollmentService enrollmentService;

    public CourseEnrollmentController(CourseEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<List<CourseEnrollmentDTO>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseEnrollmentDTO> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<CourseEnrollmentDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByTrainee(traineeId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CourseEnrollmentDTO>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourse(courseId));
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<List<CourseEnrollmentDTO>> getByBatch(@PathVariable Long batchId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByBatch(batchId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<CourseEnrollmentDTO>> getByStatus(@PathVariable CourseEnrollment.EnrollmentStatus status) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<CourseEnrollmentDTO> createEnrollment(@RequestBody CourseEnrollment e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.createEnrollment(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseEnrollmentDTO> updateEnrollment(@PathVariable Long id, @RequestBody CourseEnrollment e) {
        return ResponseEntity.ok(enrollmentService.updateEnrollment(id, e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}
