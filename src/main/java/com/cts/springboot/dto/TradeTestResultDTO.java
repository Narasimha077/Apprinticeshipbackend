package com.cts.springboot.dto;

import com.cts.springboot.model.TradeTestResult;
import java.time.LocalDate;

public class TradeTestResultDTO {
    private Long finalResultID;
    private Long testID;
    private Long traineeID;
    private TradeTestResult.OverallOutcome overallOutcome;
    private Boolean reassessmentRequired;
    private LocalDate publishedDate;
    private TradeTestResult.ResultStatus status;

    public TradeTestResultDTO() {}

    public static TradeTestResultDTO fromEntity(TradeTestResult r) {
        TradeTestResultDTO dto = new TradeTestResultDTO();
        dto.finalResultID = r.getFinalResultID();
        dto.testID = r.getTradeTest() != null ? r.getTradeTest().getTestID() : null;
        dto.traineeID = r.getTrainee() != null ? r.getTrainee().getTraineeID() : null;
        dto.overallOutcome = r.getOverallOutcome();
        dto.reassessmentRequired = r.getReassessmentRequired();
        dto.publishedDate = r.getPublishedDate();
        dto.status = r.getStatus();
        return dto;
    }

    public Long getFinalResultID() { return finalResultID; }
    public void setFinalResultID(Long finalResultID) { this.finalResultID = finalResultID; }
    public Long getTestID() { return testID; }
    public void setTestID(Long testID) { this.testID = testID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public TradeTestResult.OverallOutcome getOverallOutcome() { return overallOutcome; }
    public void setOverallOutcome(TradeTestResult.OverallOutcome overallOutcome) { this.overallOutcome = overallOutcome; }
    public Boolean getReassessmentRequired() { return reassessmentRequired; }
    public void setReassessmentRequired(Boolean reassessmentRequired) { this.reassessmentRequired = reassessmentRequired; }
    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }
    public TradeTestResult.ResultStatus getStatus() { return status; }
    public void setStatus(TradeTestResult.ResultStatus status) { this.status = status; }
}
