package com.cts.springboot.repository;

import com.cts.springboot.model.TrainingBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrainingBatchRepository extends JpaRepository<TrainingBatch, Long> {

    List<TrainingBatch> findByCourse_CourseID(Long courseID);

    List<TrainingBatch> findByStatus(TrainingBatch.BatchStatus status);

    Optional<TrainingBatch> findByBatchCode(String batchCode);

    List<TrainingBatch> findByTrainerID(Long trainerID);

    List<TrainingBatch> findByCourse_CourseIDAndStatus(Long courseID, TrainingBatch.BatchStatus status);

    boolean existsByBatchCode(String batchCode);
}
