package com.cts.springboot.repository;

import com.cts.springboot.model.OJTAttendanceSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OJTAttendanceSummaryRepository extends JpaRepository<OJTAttendanceSummary, Long> {

    List<OJTAttendanceSummary> findByTrainee_TraineeID(Long traineeID);

    List<OJTAttendanceSummary> findByPlacement_PlacementID(Long placementID);

    List<OJTAttendanceSummary> findByMonthAndYear(Integer month, Integer year);

    List<OJTAttendanceSummary> findByStipendEligible(Boolean stipendEligible);

    List<OJTAttendanceSummary> findByStatus(OJTAttendanceSummary.SummaryStatus status);

    Optional<OJTAttendanceSummary> findByPlacement_PlacementIDAndMonthAndYear(
            Long placementID, Integer month, Integer year);

    @Query("SELECT s FROM OJTAttendanceSummary s WHERE s.year = :year AND s.stipendEligible = true " +
           "AND s.status = 'APPROVED'")
    List<OJTAttendanceSummary> findApprovedEligibleByYear(@Param("year") Integer year);

    List<OJTAttendanceSummary> findByMonthAndYearAndStatus(Integer month, Integer year,
            OJTAttendanceSummary.SummaryStatus status);
}
