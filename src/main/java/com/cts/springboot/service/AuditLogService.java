package com.cts.springboot.service;

import com.cts.springboot.dto.AuditLogDTO;
import com.cts.springboot.model.AuditLog;
import com.cts.springboot.repository.AuditLogRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public List<AuditLogDTO> getAllLogs() {
        return auditLogRepository.findAll().stream()
                .map(AuditLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public AuditLogDTO getLogById(Long id) {
        return AuditLogDTO.fromEntity(auditLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AuditLog not found: " + id)));
    }

    public List<AuditLogDTO> getLogsByUser(Long userId) {
        return auditLogRepository.findByUserID(userId).stream()
                .map(AuditLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<AuditLogDTO> getLogsByModule(String module) {
        return auditLogRepository.findByModule(module).stream()
                .map(AuditLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public AuditLogDTO createLog(AuditLog log) {
        log.setTimestamp(LocalDateTime.now());
        return AuditLogDTO.fromEntity(auditLogRepository.save(log));
    }
}
