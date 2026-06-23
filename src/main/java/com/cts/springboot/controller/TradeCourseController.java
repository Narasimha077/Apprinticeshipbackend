package com.cts.springboot.controller;

import com.cts.springboot.dto.TradeCourseDTO;
import com.cts.springboot.model.TradeCourse;
import com.cts.springboot.service.TradeCourseService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trade-courses")
@SecurityRequirement(name = "bearerAuth")
public class TradeCourseController {

    private final TradeCourseService tradeCourseService;

    public TradeCourseController(TradeCourseService tradeCourseService) {
        this.tradeCourseService = tradeCourseService;
    }

    @GetMapping
    public ResponseEntity<List<TradeCourseDTO>> getAllCourses() {
        return ResponseEntity.ok(tradeCourseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeCourseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(tradeCourseService.getCourseById(id));
    }

    @GetMapping("/sector/{sector}")
    public ResponseEntity<List<TradeCourseDTO>> getCoursesBySector(@PathVariable String sector) {
        return ResponseEntity.ok(tradeCourseService.getCoursesBySector(sector));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TradeCourseDTO>> getCoursesByStatus(@PathVariable TradeCourse.CourseStatus status) {
        return ResponseEntity.ok(tradeCourseService.getCoursesByStatus(status));
    }

    @PostMapping
    public ResponseEntity<TradeCourseDTO> createCourse(@RequestBody TradeCourse c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tradeCourseService.createCourse(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeCourseDTO> updateCourse(@PathVariable Long id, @RequestBody TradeCourse c) {
        return ResponseEntity.ok(tradeCourseService.updateCourse(id, c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        tradeCourseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
