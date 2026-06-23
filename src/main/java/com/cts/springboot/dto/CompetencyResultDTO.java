package com.cts.springboot.dto;

import com.cts.springboot.model.CompetencyResult;
import com.cts.springboot.model.CompetencyUnit;
import java.time.LocalDate;

public class CompetencyResultDTO {
    private Long resultID;
    private Long testID;
    private Long traineeID;
    private Long unitID;
    private CompetencyUnit.AssessmentMethod assessmentMethod;
    private Double marksObtained;
    private Double maxMarks;
    private CompetencyResult.Outcome outcome;
    private Long assessedByID;
    private LocalDate assessmentDate;

    public CompetencyResultDTO() {}

    public static CompetencyResultDTO fromEntity(CompetencyResult r) {
        CompetencyResultDTO dto = new CompetencyResultDTO();
        dto.resultID = r.getResultID();
        dto.testID = r.getTradeTest() != null ? r.getTradeTest().getTestID() : null;
        dto.traineeID = r.getTrainee() != null ? r.getTrainee().getTraineeID() : null;
        dto.unitID = r.getUnit() != null ? r.getUnit().getUnitID() : null;
        dto.assessmentMethod = r.getAssessmentMethod();
        dto.marksObtained = r.getMarksObtained();
        dto.maxMarks = r.getMaxMarks();
        dto.outcome = r.getOutcome();
        dto.assessedByID = r.getAssessedByID();
        dto.assessmentDate = r.getAssessmentDate();
        return dto;
    }

    public Long getResultID() { return resultID; }
    public void setResultID(Long resultID) { this.resultID = resultID; }
    public Long getTestID() { return testID; }
    public void setTestID(Long testID) { this.testID = testID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getUnitID() { return unitID; }
    public void setUnitID(Long unitID) { this.unitID = unitID; }
    public CompetencyUnit.AssessmentMethod getAssessmentMethod() { return assessmentMethod; }
    public void setAssessmentMethod(CompetencyUnit.AssessmentMethod assessmentMethod) { this.assessmentMethod = assessmentMethod; }
    public Double getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Double marksObtained) { this.marksObtained = marksObtained; }
    public Double getMaxMarks() { return maxMarks; }
    public void setMaxMarks(Double maxMarks) { this.maxMarks = maxMarks; }
    public CompetencyResult.Outcome getOutcome() { return outcome; }
    public void setOutcome(CompetencyResult.Outcome outcome) { this.outcome = outcome; }
    public Long getAssessedByID() { return assessedByID; }
    public void setAssessedByID(Long assessedByID) { this.assessedByID = assessedByID; }
    public LocalDate getAssessmentDate() { return assessmentDate; }
    public void setAssessmentDate(LocalDate assessmentDate) { this.assessmentDate = assessmentDate; }
}
