package com.cts.springboot.dto;

import com.cts.springboot.model.TradeTest;
import java.time.LocalDate;

public class TradeTestDTO {
    private Long testID;
    private Long courseID;
    private Long batchID;
    private Long assessorID;
    private LocalDate testDate;
    private Long venueID;
    private TradeTest.TradeTestStatus status;

    public TradeTestDTO() {}

    public static TradeTestDTO fromEntity(TradeTest t) {
        TradeTestDTO dto = new TradeTestDTO();
        dto.testID = t.getTestID();
        dto.courseID = t.getCourse() != null ? t.getCourse().getCourseID() : null;
        dto.batchID = t.getBatch() != null ? t.getBatch().getBatchID() : null;
        dto.assessorID = t.getAssessorID();
        dto.testDate = t.getTestDate();
        dto.venueID = t.getVenueID();
        dto.status = t.getStatus();
        return dto;
    }

    public Long getTestID() { return testID; }
    public void setTestID(Long testID) { this.testID = testID; }
    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
    public Long getBatchID() { return batchID; }
    public void setBatchID(Long batchID) { this.batchID = batchID; }
    public Long getAssessorID() { return assessorID; }
    public void setAssessorID(Long assessorID) { this.assessorID = assessorID; }
    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }
    public Long getVenueID() { return venueID; }
    public void setVenueID(Long venueID) { this.venueID = venueID; }
    public TradeTest.TradeTestStatus getStatus() { return status; }
    public void setStatus(TradeTest.TradeTestStatus status) { this.status = status; }
}
