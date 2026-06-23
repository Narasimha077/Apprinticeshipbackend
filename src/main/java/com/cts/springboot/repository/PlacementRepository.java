package com.cts.springboot.repository;

import com.cts.springboot.model.Placement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlacementRepository extends JpaRepository<Placement, Long> {

    List<Placement> findByTrainee_TraineeID(Long traineeID);

    List<Placement> findByEmployer_EmployerID(Long employerID);

    List<Placement> findByStatus(Placement.PlacementStatus status);

    Optional<Placement> findByTrainee_TraineeIDAndStatus(Long traineeID, Placement.PlacementStatus status);

    List<Placement> findByVacancy_VacancyID(Long vacancyID);

    long countByEmployer_EmployerIDAndStatus(Long employerID, Placement.PlacementStatus status);

    boolean existsByTrainee_TraineeIDAndStatus(Long traineeID, Placement.PlacementStatus status);
}
