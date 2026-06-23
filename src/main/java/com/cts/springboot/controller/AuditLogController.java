package com.cts.springboot.controller;

import com.cts.springboot.dto.AuditLogDTO;
import com.cts.springboot.model.AuditLog;
import com.cts.springboot.service.AuditLogService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@SecurityRequirement(name = "bearerAuth")
public class AuditLogController {

    private final AuditLogService auditLogService;

    public AuditLogController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    @GetMapping
    public ResponseEntity<List<AuditLogDTO>> getAllLogs() {
        return ResponseEntity.ok(auditLogService.getAllLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLogDTO> getLogById(@PathVariable Long id) {
        return ResponseEntity.ok(auditLogService.getLogById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogDTO>> getLogsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogService.getLogsByUser(userId));
    }

    @GetMapping("/module/{module}")
    public ResponseEntity<List<AuditLogDTO>> getLogsByModule(@PathVariable String module) {
        return ResponseEntity.ok(auditLogService.getLogsByModule(module));
    }

    @PostMapping
    public ResponseEntity<AuditLogDTO> createLog(@RequestBody AuditLog log) {
        return ResponseEntity.status(HttpStatus.CREATED).body(auditLogService.createLog(log));
    }
}
