package com.cts.springboot.service;

import com.cts.springboot.dto.OJTLogDTO;
import com.cts.springboot.model.OJTLog;
import com.cts.springboot.repository.OJTLogRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OJTLogService {

    private final OJTLogRepository ojtLogRepository;

    public OJTLogService(OJTLogRepository ojtLogRepository) {
        this.ojtLogRepository = ojtLogRepository;
    }

    public List<OJTLogDTO> getAllLogs() {
        return ojtLogRepository.findAll().stream()
                .map(OJTLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public OJTLogDTO getLogById(Long id) {
        return OJTLogDTO.fromEntity(getRawLogById(id));
    }

    public OJTLog getRawLogById(Long id) {
        return ojtLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OJTLog not found: " + id));
    }

    public List<OJTLogDTO> getLogsByTrainee(Long traineeId) {
        return ojtLogRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(OJTLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OJTLogDTO> getLogsByPlacement(Long placementId) {
        return ojtLogRepository.findByPlacement_PlacementID(placementId).stream()
                .map(OJTLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OJTLogDTO> getLogsByStatus(OJTLog.OJTLogStatus status) {
        return ojtLogRepository.findByStatus(status).stream()
                .map(OJTLogDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public OJTLogDTO submitLog(OJTLog log) {
        log.setStatus(OJTLog.OJTLogStatus.SUBMITTED);
        log.setTraineeSubmittedAt(LocalDateTime.now());
        return OJTLogDTO.fromEntity(ojtLogRepository.save(log));
    }

    public OJTLogDTO confirmLog(Long id) {
        OJTLog log = getRawLogById(id);
        log.setStatus(OJTLog.OJTLogStatus.SUPERVISOR_CONFIRMED);
        return OJTLogDTO.fromEntity(ojtLogRepository.save(log));
    }

    public OJTLogDTO rejectLog(Long id) {
        OJTLog log = getRawLogById(id);
        log.setStatus(OJTLog.OJTLogStatus.REJECTED);
        return OJTLogDTO.fromEntity(ojtLogRepository.save(log));
    }

    public OJTLogDTO updateLog(Long id, OJTLog u) {
        OJTLog e = getRawLogById(id);
        e.setLogDate(u.getLogDate());
        e.setTasksPerformed(u.getTasksPerformed());
        e.setHoursWorked(u.getHoursWorked());
        e.setStatus(u.getStatus());
        e.setPlacement(u.getPlacement());
        e.setTrainee(u.getTrainee());
        return OJTLogDTO.fromEntity(ojtLogRepository.save(e));
    }

    public void deleteLog(Long id) {
        ojtLogRepository.deleteById(id);
    }
}
