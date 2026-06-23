package com.cts.springboot.controller;

import com.cts.springboot.dto.OJTLogDTO;
import com.cts.springboot.model.OJTLog;
import com.cts.springboot.service.OJTLogService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ojt-logs")
@SecurityRequirement(name = "bearerAuth")
public class OJTLogController {

    private final OJTLogService ojtLogService;

    public OJTLogController(OJTLogService ojtLogService) {
        this.ojtLogService = ojtLogService;
    }

    @GetMapping
    public ResponseEntity<List<OJTLogDTO>> getAllLogs() {
        return ResponseEntity.ok(ojtLogService.getAllLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OJTLogDTO> getLogById(@PathVariable Long id) {
        return ResponseEntity.ok(ojtLogService.getLogById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<OJTLogDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(ojtLogService.getLogsByTrainee(traineeId));
    }

    @GetMapping("/placement/{placementId}")
    public ResponseEntity<List<OJTLogDTO>> getByPlacement(@PathVariable Long placementId) {
        return ResponseEntity.ok(ojtLogService.getLogsByPlacement(placementId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OJTLogDTO>> getByStatus(@PathVariable OJTLog.OJTLogStatus status) {
        return ResponseEntity.ok(ojtLogService.getLogsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<OJTLogDTO> submitLog(@RequestBody OJTLog log) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ojtLogService.submitLog(log));
    }

    @PutMapping("/{id}/confirm")
    public ResponseEntity<OJTLogDTO> confirmLog(@PathVariable Long id) {
        return ResponseEntity.ok(ojtLogService.confirmLog(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<OJTLogDTO> rejectLog(@PathVariable Long id) {
        return ResponseEntity.ok(ojtLogService.rejectLog(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OJTLogDTO> updateLog(@PathVariable Long id, @RequestBody OJTLog log) {
        return ResponseEntity.ok(ojtLogService.updateLog(id, log));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id) {
        ojtLogService.deleteLog(id);
        return ResponseEntity.noContent().build();
    }
}
