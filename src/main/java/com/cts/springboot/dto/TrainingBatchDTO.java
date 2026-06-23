package com.cts.springboot.dto;

import com.cts.springboot.model.TrainingBatch;
import java.time.LocalDate;

public class TrainingBatchDTO {
    private Long batchID;
    private Long courseID;
    private String batchCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long trainerID;
    private Long venueID;
    private Integer capacity;
    private TrainingBatch.BatchStatus status;

    public TrainingBatchDTO() {}

    public static TrainingBatchDTO fromEntity(TrainingBatch b) {
        TrainingBatchDTO dto = new TrainingBatchDTO();
        dto.batchID = b.getBatchID();
        dto.courseID = b.getCourse() != null ? b.getCourse().getCourseID() : null;
        dto.batchCode = b.getBatchCode();
        dto.startDate = b.getStartDate();
        dto.endDate = b.getEndDate();
        dto.trainerID = b.getTrainerID();
        dto.venueID = b.getVenueID();
        dto.capacity = b.getCapacity();
        dto.status = b.getStatus();
        return dto;
    }

    public Long getBatchID() { return batchID; }
    public void setBatchID(Long batchID) { this.batchID = batchID; }
    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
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
    public TrainingBatch.BatchStatus getStatus() { return status; }
    public void setStatus(TrainingBatch.BatchStatus status) { this.status = status; }
}
