package com.cts.springboot.service;

import com.cts.springboot.dto.TrainingBatchDTO;
import com.cts.springboot.model.TrainingBatch;
import com.cts.springboot.repository.TrainingBatchRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainingBatchService {

    private final TrainingBatchRepository trainingBatchRepository;

    public TrainingBatchService(TrainingBatchRepository trainingBatchRepository) {
        this.trainingBatchRepository = trainingBatchRepository;
    }

    public List<TrainingBatchDTO> getAllBatches() {
        return trainingBatchRepository.findAll().stream()
                .map(TrainingBatchDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TrainingBatchDTO getBatchById(Long id) {
        return TrainingBatchDTO.fromEntity(getRawBatchById(id));
    }

    public TrainingBatch getRawBatchById(Long id) {
        return trainingBatchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TrainingBatch not found: " + id));
    }

    public List<TrainingBatchDTO> getBatchesByCourse(Long courseId) {
        return trainingBatchRepository.findByCourse_CourseID(courseId).stream()
                .map(TrainingBatchDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TrainingBatchDTO> getBatchesByStatus(TrainingBatch.BatchStatus status) {
        return trainingBatchRepository.findByStatus(status).stream()
                .map(TrainingBatchDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TrainingBatchDTO createBatch(TrainingBatch b) {
        return TrainingBatchDTO.fromEntity(trainingBatchRepository.save(b));
    }

    public TrainingBatchDTO updateBatch(Long id, TrainingBatch u) {
        TrainingBatch e = getRawBatchById(id);
        e.setBatchCode(u.getBatchCode());
        e.setStartDate(u.getStartDate());
        e.setEndDate(u.getEndDate());
        e.setTrainerID(u.getTrainerID());
        e.setVenueID(u.getVenueID());
        e.setCapacity(u.getCapacity());
        e.setStatus(u.getStatus());
        e.setCourse(u.getCourse());
        return TrainingBatchDTO.fromEntity(trainingBatchRepository.save(e));
    }

    public void deleteBatch(Long id) {
        trainingBatchRepository.deleteById(id);
    }
}
