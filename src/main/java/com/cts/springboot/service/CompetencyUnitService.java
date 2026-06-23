package com.cts.springboot.service;

import com.cts.springboot.dto.CompetencyUnitDTO;
import com.cts.springboot.model.CompetencyUnit;
import com.cts.springboot.repository.CompetencyUnitRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompetencyUnitService {

    private final CompetencyUnitRepository competencyUnitRepository;

    public CompetencyUnitService(CompetencyUnitRepository competencyUnitRepository) {
        this.competencyUnitRepository = competencyUnitRepository;
    }

    public List<CompetencyUnitDTO> getAllUnits() {
        return competencyUnitRepository.findAll().stream()
                .map(CompetencyUnitDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CompetencyUnitDTO getUnitById(Long id) {
        return CompetencyUnitDTO.fromEntity(getRawUnitById(id));
    }

    public CompetencyUnit getRawUnitById(Long id) {
        return competencyUnitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CompetencyUnit not found: " + id));
    }

    public List<CompetencyUnitDTO> getUnitsByCourse(Long courseId) {
        return competencyUnitRepository.findByCourse_CourseID(courseId).stream()
                .map(CompetencyUnitDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CompetencyUnitDTO> getUnitsByAssessmentMethod(CompetencyUnit.AssessmentMethod method) {
        return competencyUnitRepository.findByAssessmentMethod(method).stream()
                .map(CompetencyUnitDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CompetencyUnitDTO createUnit(CompetencyUnit u) {
        return CompetencyUnitDTO.fromEntity(competencyUnitRepository.save(u));
    }

    public CompetencyUnitDTO updateUnit(Long id, CompetencyUnit u) {
        CompetencyUnit e = getRawUnitById(id);
        e.setUnitName(u.getUnitName());
        e.setUnitCode(u.getUnitCode());
        e.setPerformanceCriteria(u.getPerformanceCriteria());
        e.setEvidenceRequired(u.getEvidenceRequired());
        e.setAssessmentMethod(u.getAssessmentMethod());
        e.setStatus(u.getStatus());
        e.setCourse(u.getCourse());
        return CompetencyUnitDTO.fromEntity(competencyUnitRepository.save(e));
    }

    public void deleteUnit(Long id) {
        competencyUnitRepository.deleteById(id);
    }
}
