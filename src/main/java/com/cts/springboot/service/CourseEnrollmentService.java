package com.cts.springboot.service;

import com.cts.springboot.dto.CourseEnrollmentDTO;
import com.cts.springboot.model.CourseEnrollment;
import com.cts.springboot.repository.CourseEnrollmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseEnrollmentService {

    private final CourseEnrollmentRepository enrollmentRepository;

    public CourseEnrollmentService(CourseEnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<CourseEnrollmentDTO> getAllEnrollments() {
        return enrollmentRepository.findAll().stream()
                .map(CourseEnrollmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CourseEnrollmentDTO getEnrollmentById(Long id) {
        return CourseEnrollmentDTO.fromEntity(getRawEnrollmentById(id));
    }

    public CourseEnrollment getRawEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found: " + id));
    }

    public List<CourseEnrollmentDTO> getEnrollmentsByTrainee(Long traineeId) {
        return enrollmentRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(CourseEnrollmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CourseEnrollmentDTO> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourse_CourseID(courseId).stream()
                .map(CourseEnrollmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CourseEnrollmentDTO> getEnrollmentsByBatch(Long batchId) {
        return enrollmentRepository.findByBatch_BatchID(batchId).stream()
                .map(CourseEnrollmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CourseEnrollmentDTO> getEnrollmentsByStatus(CourseEnrollment.EnrollmentStatus status) {
        return enrollmentRepository.findByStatus(status).stream()
                .map(CourseEnrollmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CourseEnrollmentDTO createEnrollment(CourseEnrollment e) {
        return CourseEnrollmentDTO.fromEntity(enrollmentRepository.save(e));
    }

    public CourseEnrollmentDTO updateEnrollment(Long id, CourseEnrollment u) {
        CourseEnrollment e = getRawEnrollmentById(id);
        e.setEnrollmentDate(u.getEnrollmentDate());
        e.setExpectedCompletionDate(u.getExpectedCompletionDate());
        e.setOjtStartDate(u.getOjtStartDate());
        e.setStatus(u.getStatus());
        e.setTrainee(u.getTrainee());
        e.setCourse(u.getCourse());
        e.setBatch(u.getBatch());
        return CourseEnrollmentDTO.fromEntity(enrollmentRepository.save(e));
    }

    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }
}
