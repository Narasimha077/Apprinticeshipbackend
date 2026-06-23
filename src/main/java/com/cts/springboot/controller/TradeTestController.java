package com.cts.springboot.controller;

import com.cts.springboot.dto.TradeTestDTO;
import com.cts.springboot.model.TradeTest;
import com.cts.springboot.service.TradeTestService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trade-tests")
@SecurityRequirement(name = "bearerAuth")
public class TradeTestController {

    private final TradeTestService tradeTestService;

    public TradeTestController(TradeTestService tradeTestService) {
        this.tradeTestService = tradeTestService;
    }

    @GetMapping
    public ResponseEntity<List<TradeTestDTO>> getAllTests() {
        return ResponseEntity.ok(tradeTestService.getAllTests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeTestDTO> getTestById(@PathVariable Long id) {
        return ResponseEntity.ok(tradeTestService.getTestById(id));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<TradeTestDTO>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(tradeTestService.getTestsByCourse(courseId));
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<List<TradeTestDTO>> getByBatch(@PathVariable Long batchId) {
        return ResponseEntity.ok(tradeTestService.getTestsByBatch(batchId));
    }

    @GetMapping("/assessor/{assessorId}")
    public ResponseEntity<List<TradeTestDTO>> getByAssessor(@PathVariable Long assessorId) {
        return ResponseEntity.ok(tradeTestService.getTestsByAssessor(assessorId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TradeTestDTO>> getByStatus(@PathVariable TradeTest.TradeTestStatus status) {
        return ResponseEntity.ok(tradeTestService.getTestsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<TradeTestDTO> scheduleTest(@RequestBody TradeTest t) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tradeTestService.scheduleTest(t));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeTestDTO> updateTest(@PathVariable Long id, @RequestBody TradeTest t) {
        return ResponseEntity.ok(tradeTestService.updateTest(id, t));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<TradeTestDTO> cancelTest(@PathVariable Long id) {
        return ResponseEntity.ok(tradeTestService.cancelTest(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTest(@PathVariable Long id) {
        tradeTestService.deleteTest(id);
        return ResponseEntity.noContent().build();
    }
}
