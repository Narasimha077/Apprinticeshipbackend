package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "trade_test")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long testID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseID", nullable = false)
    private TradeCourse course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batchID", nullable = false)
    private TrainingBatch batch;

    private Long assessorID;
    private LocalDate testDate;
    private Long venueID;

    @Enumerated(EnumType.STRING)
    private TradeTestStatus status;

    public enum TradeTestStatus {
        SCHEDULED, CONDUCTED, RESULTS_DECLARED, CANCELLED
    }

    public Long getTestID() { return testID; }
    public void setTestID(Long testID) { this.testID = testID; }
    public TradeCourse getCourse() { return course; }
    public void setCourse(TradeCourse course) { this.course = course; }
    public TrainingBatch getBatch() { return batch; }
    public void setBatch(TrainingBatch batch) { this.batch = batch; }
    public Long getAssessorID() { return assessorID; }
    public void setAssessorID(Long assessorID) { this.assessorID = assessorID; }
    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }
    public Long getVenueID() { return venueID; }
    public void setVenueID(Long venueID) { this.venueID = venueID; }
    public TradeTestStatus getStatus() { return status; }
    public void setStatus(TradeTestStatus status) { this.status = status; }
}
