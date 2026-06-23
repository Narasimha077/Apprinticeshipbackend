package com.cts.springboot.repository;

import com.cts.springboot.model.CompetencyResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompetencyResultRepository extends JpaRepository<CompetencyResult, Long> {

    List<CompetencyResult> findByTradeTest_TestID(Long testID);

    List<CompetencyResult> findByTrainee_TraineeID(Long traineeID);

    List<CompetencyResult> findByUnit_UnitID(Long unitID);

    List<CompetencyResult> findByOutcome(CompetencyResult.Outcome outcome);

    Optional<CompetencyResult> findByTradeTest_TestIDAndTrainee_TraineeIDAndUnit_UnitID(
            Long testID, Long traineeID, Long unitID);

    List<CompetencyResult> findByTrainee_TraineeIDAndOutcome(Long traineeID, CompetencyResult.Outcome outcome);

    @Query("SELECT COUNT(r) FROM CompetencyResult r WHERE r.tradeTest.testID = :testId " +
           "AND r.outcome = 'COMPETENT'")
    long countCompetentByTest(@Param("testId") Long testId);

    @Query("SELECT r FROM CompetencyResult r WHERE r.trainee.traineeID = :traineeId " +
           "AND r.tradeTest.testID = :testId")
    List<CompetencyResult> findByTraineeAndTest(@Param("traineeId") Long traineeId,
            @Param("testId") Long testId);
}
