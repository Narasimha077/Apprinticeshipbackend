package com.cts.springboot.repository;

import com.cts.springboot.model.CompetencyUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompetencyUnitRepository extends JpaRepository<CompetencyUnit, Long> {

    List<CompetencyUnit> findByCourse_CourseID(Long courseID);

    List<CompetencyUnit> findByAssessmentMethod(CompetencyUnit.AssessmentMethod assessmentMethod);

    List<CompetencyUnit> findByStatus(CompetencyUnit.UnitStatus status);

    Optional<CompetencyUnit> findByUnitCode(String unitCode);

    List<CompetencyUnit> findByCourse_CourseIDAndStatus(Long courseID, CompetencyUnit.UnitStatus status);

    boolean existsByUnitCode(String unitCode);
}
