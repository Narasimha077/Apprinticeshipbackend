package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "trade_test_result")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeTestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long finalResultID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "testID", nullable = false)
    private TradeTest tradeTest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @Enumerated(EnumType.STRING)
    private OverallOutcome overallOutcome;

    private Boolean reassessmentRequired;
    private LocalDate publishedDate;

    @Enumerated(EnumType.STRING)
    private ResultStatus status;

    public enum OverallOutcome {
        PASS, FAIL, ABSENT
    }

    public enum ResultStatus {
        DRAFT, PUBLISHED
    }

    public Long getFinalResultID() { return finalResultID; }
    public void setFinalResultID(Long finalResultID) { this.finalResultID = finalResultID; }
    public TradeTest getTradeTest() { return tradeTest; }
    public void setTradeTest(TradeTest tradeTest) { this.tradeTest = tradeTest; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public OverallOutcome getOverallOutcome() { return overallOutcome; }
    public void setOverallOutcome(OverallOutcome overallOutcome) { this.overallOutcome = overallOutcome; }
    public Boolean getReassessmentRequired() { return reassessmentRequired; }
    public void setReassessmentRequired(Boolean reassessmentRequired) { this.reassessmentRequired = reassessmentRequired; }
    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }
    public ResultStatus getStatus() { return status; }
    public void setStatus(ResultStatus status) { this.status = status; }
}
