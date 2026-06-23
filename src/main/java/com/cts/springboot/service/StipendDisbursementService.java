package com.cts.springboot.service;

import com.cts.springboot.dto.StipendDisbursementDTO;
import com.cts.springboot.model.StipendDisbursement;
import com.cts.springboot.repository.StipendDisbursementRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StipendDisbursementService {

    private final StipendDisbursementRepository stipendRepository;

    public StipendDisbursementService(StipendDisbursementRepository stipendRepository) {
        this.stipendRepository = stipendRepository;
    }

    public List<StipendDisbursementDTO> getAllDisbursements() {
        return stipendRepository.findAll().stream()
                .map(StipendDisbursementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public StipendDisbursementDTO getDisbursementById(Long id) {
        return StipendDisbursementDTO.fromEntity(getRawDisbursementById(id));
    }

    public StipendDisbursement getRawDisbursementById(Long id) {
        return stipendRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StipendDisbursement not found: " + id));
    }

    public List<StipendDisbursementDTO> getDisbursementsByTrainee(Long traineeId) {
        return stipendRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(StipendDisbursementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<StipendDisbursementDTO> getDisbursementsByPlacement(Long placementId) {
        return stipendRepository.findByPlacement_PlacementID(placementId).stream()
                .map(StipendDisbursementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<StipendDisbursementDTO> getDisbursementsByMonthAndYear(Integer month, Integer year) {
        return stipendRepository.findByMonthAndYear(month, year).stream()
                .map(StipendDisbursementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<StipendDisbursementDTO> getDisbursementsByStatus(StipendDisbursement.DisbursementStatus status) {
        return stipendRepository.findByStatus(status).stream()
                .map(StipendDisbursementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public StipendDisbursementDTO createDisbursement(StipendDisbursement d) {
        d.setStatus(StipendDisbursement.DisbursementStatus.PENDING);
        return StipendDisbursementDTO.fromEntity(stipendRepository.save(d));
    }

    public StipendDisbursementDTO approveDisbursement(Long id) {
        StipendDisbursement e = getRawDisbursementById(id);
        e.setStatus(StipendDisbursement.DisbursementStatus.APPROVED);
        return StipendDisbursementDTO.fromEntity(stipendRepository.save(e));
    }

    public StipendDisbursementDTO markDisbursed(Long id) {
        StipendDisbursement e = getRawDisbursementById(id);
        e.setStatus(StipendDisbursement.DisbursementStatus.DISBURSED);
        e.setDisbursedDate(LocalDate.now());
        return StipendDisbursementDTO.fromEntity(stipendRepository.save(e));
    }

    public StipendDisbursementDTO withholdDisbursement(Long id) {
        StipendDisbursement e = getRawDisbursementById(id);
        e.setStatus(StipendDisbursement.DisbursementStatus.WITHHELD);
        return StipendDisbursementDTO.fromEntity(stipendRepository.save(e));
    }

    public StipendDisbursementDTO updateDisbursement(Long id, StipendDisbursement u) {
        StipendDisbursement e = getRawDisbursementById(id);
        e.setMonth(u.getMonth());
        e.setYear(u.getYear());
        e.setAttendancePercent(u.getAttendancePercent());
        e.setStipendAmount(u.getStipendAmount());
        e.setDisbursedDate(u.getDisbursedDate());
        e.setStatus(u.getStatus());
        e.setTrainee(u.getTrainee());
        e.setPlacement(u.getPlacement());
        return StipendDisbursementDTO.fromEntity(stipendRepository.save(e));
    }
}
