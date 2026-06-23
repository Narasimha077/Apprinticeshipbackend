package com.cts.springboot.repository;

import com.cts.springboot.model.TradeTestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TradeTestResultRepository extends JpaRepository<TradeTestResult, Long> {

    List<TradeTestResult> findByTradeTest_TestID(Long testID);

    List<TradeTestResult> findByTrainee_TraineeID(Long traineeID);

    List<TradeTestResult> findByOverallOutcome(TradeTestResult.OverallOutcome overallOutcome);

    List<TradeTestResult> findByReassessmentRequired(Boolean reassessmentRequired);

    List<TradeTestResult> findByStatus(TradeTestResult.ResultStatus status);

    Optional<TradeTestResult> findByTradeTest_TestIDAndTrainee_TraineeID(Long testID, Long traineeID);

    List<TradeTestResult> findByTrainee_TraineeIDAndOverallOutcome(Long traineeID,
            TradeTestResult.OverallOutcome outcome);

    long countByTradeTest_TestIDAndOverallOutcome(Long testID, TradeTestResult.OverallOutcome outcome);
}
