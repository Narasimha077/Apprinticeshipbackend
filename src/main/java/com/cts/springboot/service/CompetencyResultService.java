package com.cts.springboot.service;

import com.cts.springboot.dto.CompetencyResultDTO;
import com.cts.springboot.model.CompetencyResult;
import com.cts.springboot.repository.CompetencyResultRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompetencyResultService {

    private final CompetencyResultRepository competencyResultRepository;

    public CompetencyResultService(CompetencyResultRepository competencyResultRepository) {
        this.competencyResultRepository = competencyResultRepository;
    }

    public List<CompetencyResultDTO> getAllResults() {
        return competencyResultRepository.findAll().stream()
                .map(CompetencyResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CompetencyResultDTO getResultById(Long id) {
        return CompetencyResultDTO.fromEntity(getRawResultById(id));
    }

    public CompetencyResult getRawResultById(Long id) {
        return competencyResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CompetencyResult not found: " + id));
    }

    public List<CompetencyResultDTO> getResultsByTest(Long testId) {
        return competencyResultRepository.findByTradeTest_TestID(testId).stream()
                .map(CompetencyResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CompetencyResultDTO> getResultsByTrainee(Long traineeId) {
        return competencyResultRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(CompetencyResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CompetencyResultDTO> getResultsByUnit(Long unitId) {
        return competencyResultRepository.findByUnit_UnitID(unitId).stream()
                .map(CompetencyResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CompetencyResultDTO> getResultsByOutcome(CompetencyResult.Outcome outcome) {
        return competencyResultRepository.findByOutcome(outcome).stream()
                .map(CompetencyResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CompetencyResultDTO createResult(CompetencyResult r) {
        if (r.getMarksObtained() != null && r.getMaxMarks() != null) {
            double pct = (r.getMarksObtained() / r.getMaxMarks()) * 100;
            r.setOutcome(pct >= 50.0
                    ? CompetencyResult.Outcome.COMPETENT
                    : CompetencyResult.Outcome.NOT_YET_COMPETENT);
        }
        return CompetencyResultDTO.fromEntity(competencyResultRepository.save(r));
    }

    public CompetencyResultDTO updateResult(Long id, CompetencyResult u) {
        CompetencyResult e = getRawResultById(id);
        e.setAssessmentMethod(u.getAssessmentMethod());
        e.setMarksObtained(u.getMarksObtained());
        e.setMaxMarks(u.getMaxMarks());
        e.setOutcome(u.getOutcome());
        e.setAssessedByID(u.getAssessedByID());
        e.setAssessmentDate(u.getAssessmentDate());
        e.setTradeTest(u.getTradeTest());
        e.setTrainee(u.getTrainee());
        e.setUnit(u.getUnit());
        return CompetencyResultDTO.fromEntity(competencyResultRepository.save(e));
    }

    public void deleteResult(Long id) {
        competencyResultRepository.deleteById(id);
    }
}
