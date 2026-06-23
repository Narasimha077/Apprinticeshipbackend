package com.cts.springboot.repository;

import com.cts.springboot.model.TradeCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TradeCourseRepository extends JpaRepository<TradeCourse, Long> {

    List<TradeCourse> findBySector(String sector);

    List<TradeCourse> findByStatus(TradeCourse.CourseStatus status);

    List<TradeCourse> findByQualificationLevel(TradeCourse.QualificationLevel qualificationLevel);

    Optional<TradeCourse> findByTradeCode(String tradeCode);

    List<TradeCourse> findBySectorAndStatus(String sector, TradeCourse.CourseStatus status);

    boolean existsByTradeCode(String tradeCode);
}
