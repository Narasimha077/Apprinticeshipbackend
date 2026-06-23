package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "competency_result")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompetencyResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resultID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "testID", nullable = false)
    private TradeTest tradeTest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unitID", nullable = false)
    private CompetencyUnit unit;

    @Enumerated(EnumType.STRING)
    private CompetencyUnit.AssessmentMethod assessmentMethod;

    private Double marksObtained;
    private Double maxMarks;

    @Enumerated(EnumType.STRING)
    private Outcome outcome;

    private Long assessedByID;
    private LocalDate assessmentDate;

    public enum Outcome {
        COMPETENT, NOT_YET_COMPETENT
    }

    public Long getResultID() { return resultID; }
    public void setResultID(Long resultID) { this.resultID = resultID; }
    public TradeTest getTradeTest() { return tradeTest; }
    public void setTradeTest(TradeTest tradeTest) { this.tradeTest = tradeTest; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public CompetencyUnit getUnit() { return unit; }
    public void setUnit(CompetencyUnit unit) { this.unit = unit; }
    public CompetencyUnit.AssessmentMethod getAssessmentMethod() { return assessmentMethod; }
    public void setAssessmentMethod(CompetencyUnit.AssessmentMethod assessmentMethod) { this.assessmentMethod = assessmentMethod; }
    public Double getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Double marksObtained) { this.marksObtained = marksObtained; }
    public Double getMaxMarks() { return maxMarks; }
    public void setMaxMarks(Double maxMarks) { this.maxMarks = maxMarks; }
    public Outcome getOutcome() { return outcome; }
    public void setOutcome(Outcome outcome) { this.outcome = outcome; }
    public Long getAssessedByID() { return assessedByID; }
    public void setAssessedByID(Long assessedByID) { this.assessedByID = assessedByID; }
    public LocalDate getAssessmentDate() { return assessmentDate; }
    public void setAssessmentDate(LocalDate assessmentDate) { this.assessmentDate = assessmentDate; }
}
