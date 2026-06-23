package com.cts.springboot.service;

import com.cts.springboot.dto.PlacementDTO;
import com.cts.springboot.model.Placement;
import com.cts.springboot.repository.PlacementRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlacementService {

    private final PlacementRepository placementRepository;

    public PlacementService(PlacementRepository placementRepository) {
        this.placementRepository = placementRepository;
    }

    public List<PlacementDTO> getAllPlacements() {
        return placementRepository.findAll().stream()
                .map(PlacementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public PlacementDTO getPlacementById(Long id) {
        return PlacementDTO.fromEntity(getRawPlacementById(id));
    }

    public Placement getRawPlacementById(Long id) {
        return placementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Placement not found: " + id));
    }

    public List<PlacementDTO> getPlacementsByTrainee(Long traineeId) {
        return placementRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(PlacementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<PlacementDTO> getPlacementsByEmployer(Long employerId) {
        return placementRepository.findByEmployer_EmployerID(employerId).stream()
                .map(PlacementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<PlacementDTO> getPlacementsByStatus(Placement.PlacementStatus status) {
        return placementRepository.findByStatus(status).stream()
                .map(PlacementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public PlacementDTO createPlacement(Placement p) {
        return PlacementDTO.fromEntity(placementRepository.save(p));
    }

    public PlacementDTO updatePlacement(Long id, Placement u) {
        Placement e = getRawPlacementById(id);
        e.setPlacementDate(u.getPlacementDate());
        e.setSupervisorName(u.getSupervisorName());
        e.setSupervisorPhone(u.getSupervisorPhone());
        e.setStatus(u.getStatus());
        e.setTrainee(u.getTrainee());
        e.setVacancy(u.getVacancy());
        e.setEmployer(u.getEmployer());
        return PlacementDTO.fromEntity(placementRepository.save(e));
    }

    public PlacementDTO updatePlacementStatus(Long id, Placement.PlacementStatus status) {
        Placement e = getRawPlacementById(id);
        e.setStatus(status);
        return PlacementDTO.fromEntity(placementRepository.save(e));
    }

    public void deletePlacement(Long id) {
        placementRepository.deleteById(id);
    }
}
