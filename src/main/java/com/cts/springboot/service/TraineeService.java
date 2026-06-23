package com.cts.springboot.service;

import com.cts.springboot.dto.TraineeDTO;
import com.cts.springboot.model.Trainee;
import com.cts.springboot.repository.TraineeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TraineeService {

    private final TraineeRepository traineeRepository;

    public TraineeService(TraineeRepository traineeRepository) {
        this.traineeRepository = traineeRepository;
    }

    public List<TraineeDTO> getAllTrainees() {
        return traineeRepository.findAll().stream()
                .map(TraineeDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TraineeDTO getTraineeById(Long id) {
        return TraineeDTO.fromEntity(getRawTraineeById(id));
    }

    public Trainee getRawTraineeById(Long id) {
        return traineeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainee not found: " + id));
    }

    public List<TraineeDTO> getTraineesByStatus(Trainee.TraineeStatus status) {
        return traineeRepository.findByStatus(status).stream()
                .map(TraineeDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TraineeDTO getTraineeByUserId(Long userId) {
        return TraineeDTO.fromEntity(traineeRepository.findByUser_UserID(userId)
                .orElseThrow(() -> new RuntimeException("Trainee not found for userId: " + userId)));
    }

    public TraineeDTO createTrainee(Trainee t) {
        return TraineeDTO.fromEntity(traineeRepository.save(t));
    }

    public TraineeDTO updateTrainee(Long id, Trainee u) {
        Trainee e = getRawTraineeById(id);
        e.setName(u.getName());
        e.setDateOfBirth(u.getDateOfBirth());
        e.setGender(u.getGender());
        e.setEducationLevel(u.getEducationLevel());
        e.setAddress(u.getAddress());
        e.setPhone(u.getPhone());
        e.setEmergencyContact(u.getEmergencyContact());
        e.setStatus(u.getStatus());
        return TraineeDTO.fromEntity(traineeRepository.save(e));
    }

    public void deleteTrainee(Long id) {
        traineeRepository.deleteById(id);
    }
}
