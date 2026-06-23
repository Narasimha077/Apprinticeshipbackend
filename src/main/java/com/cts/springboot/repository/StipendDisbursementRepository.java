package com.cts.springboot.repository;

import com.cts.springboot.model.StipendDisbursement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StipendDisbursementRepository extends JpaRepository<StipendDisbursement, Long> {

    List<StipendDisbursement> findByTrainee_TraineeID(Long traineeID);

    List<StipendDisbursement> findByPlacement_PlacementID(Long placementID);

    List<StipendDisbursement> findByMonthAndYear(Integer month, Integer year);

    List<StipendDisbursement> findByStatus(StipendDisbursement.DisbursementStatus status);

    Optional<StipendDisbursement> findByTrainee_TraineeIDAndMonthAndYear(
            Long traineeID, Integer month, Integer year);

    List<StipendDisbursement> findByMonthAndYearAndStatus(Integer month, Integer year,
            StipendDisbursement.DisbursementStatus status);

    @Query("SELECT SUM(d.stipendAmount) FROM StipendDisbursement d WHERE d.trainee.traineeID = :traineeId " +
           "AND d.status = 'DISBURSED'")
    Double sumDisbursedAmountByTrainee(@Param("traineeId") Long traineeId);

    long countByMonthAndYearAndStatus(Integer month, Integer year,
            StipendDisbursement.DisbursementStatus status);
}
