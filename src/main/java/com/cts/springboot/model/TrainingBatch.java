package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "training_batch")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainingBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long batchID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseID", nullable = false)
    private TradeCourse course;

    private String batchCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long trainerID;
    private Long venueID;
    private Integer capacity;

    @Enumerated(EnumType.STRING)
    private BatchStatus status;

    public enum BatchStatus {
        UPCOMING, ACTIVE, COMPLETED
    }

    public Long getBatchID() { return batchID; }
    public void setBatchID(Long batchID) { this.batchID = batchID; }
    public TradeCourse getCourse() { return course; }
    public void setCourse(TradeCourse course) { this.course = course; }
    public String getBatchCode() { return batchCode; }
    public void setBatchCode(String batchCode) { this.batchCode = batchCode; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Long getTrainerID() { return trainerID; }
    public void setTrainerID(Long trainerID) { this.trainerID = trainerID; }
    public Long getVenueID() { return venueID; }
    public void setVenueID(Long venueID) { this.venueID = venueID; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public BatchStatus getStatus() { return status; }
    public void setStatus(BatchStatus status) { this.status = status; }
}
