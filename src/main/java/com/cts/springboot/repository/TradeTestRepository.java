package com.cts.springboot.repository;

import com.cts.springboot.model.TradeTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TradeTestRepository extends JpaRepository<TradeTest, Long> {

    List<TradeTest> findByCourse_CourseID(Long courseID);

    List<TradeTest> findByBatch_BatchID(Long batchID);

    List<TradeTest> findByAssessorID(Long assessorID);

    List<TradeTest> findByStatus(TradeTest.TradeTestStatus status);

    List<TradeTest> findByTestDateBetween(LocalDate from, LocalDate to);

    List<TradeTest> findByAssessorIDAndStatus(Long assessorID, TradeTest.TradeTestStatus status);

    List<TradeTest> findByCourse_CourseIDAndStatus(Long courseID, TradeTest.TradeTestStatus status);

    boolean existsByBatch_BatchIDAndStatus(Long batchID, TradeTest.TradeTestStatus status);
}
