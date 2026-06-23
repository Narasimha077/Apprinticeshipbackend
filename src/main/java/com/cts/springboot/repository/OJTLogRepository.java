package com.cts.springboot.repository;

import com.cts.springboot.model.OJTLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OJTLogRepository extends JpaRepository<OJTLog, Long> {

    List<OJTLog> findByTrainee_TraineeID(Long traineeID);

    List<OJTLog> findByPlacement_PlacementID(Long placementID);

    List<OJTLog> findByStatus(OJTLog.OJTLogStatus status);

    List<OJTLog> findByTrainee_TraineeIDAndStatus(Long traineeID, OJTLog.OJTLogStatus status);

    List<OJTLog> findByLogDateBetween(LocalDate from, LocalDate to);

    List<OJTLog> findByPlacement_PlacementIDAndLogDateBetween(Long placementID, LocalDate from, LocalDate to);

    @Query("SELECT SUM(l.hoursWorked) FROM OJTLog l WHERE l.placement.placementID = :placementId " +
           "AND l.status = 'SUPERVISOR_CONFIRMED'")
    Double sumConfirmedHoursByPlacement(@Param("placementId") Long placementId);

    long countByPlacement_PlacementIDAndStatus(Long placementID, OJTLog.OJTLogStatus status);
}
