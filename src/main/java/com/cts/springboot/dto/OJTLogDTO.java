package com.cts.springboot.dto;

import com.cts.springboot.model.OJTLog;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class OJTLogDTO {
    private Long logID;
    private Long placementID;
    private Long traineeID;
    private LocalDate logDate;
    private String tasksPerformed;
    private Double hoursWorked;
    private LocalDateTime traineeSubmittedAt;
    private OJTLog.OJTLogStatus status;

    public OJTLogDTO() {}

    public static OJTLogDTO fromEntity(OJTLog o) {
        OJTLogDTO dto = new OJTLogDTO();
        dto.logID = o.getLogID();
        dto.placementID = o.getPlacement() != null ? o.getPlacement().getPlacementID() : null;
        dto.traineeID = o.getTrainee() != null ? o.getTrainee().getTraineeID() : null;
        dto.logDate = o.getLogDate();
        dto.tasksPerformed = o.getTasksPerformed();
        dto.hoursWorked = o.getHoursWorked();
        dto.traineeSubmittedAt = o.getTraineeSubmittedAt();
        dto.status = o.getStatus();
        return dto;
    }

    public Long getLogID() { return logID; }
    public void setLogID(Long logID) { this.logID = logID; }
    public Long getPlacementID() { return placementID; }
    public void setPlacementID(Long placementID) { this.placementID = placementID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }
    public String getTasksPerformed() { return tasksPerformed; }
    public void setTasksPerformed(String tasksPerformed) { this.tasksPerformed = tasksPerformed; }
    public Double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(Double hoursWorked) { this.hoursWorked = hoursWorked; }
    public LocalDateTime getTraineeSubmittedAt() { return traineeSubmittedAt; }
    public void setTraineeSubmittedAt(LocalDateTime traineeSubmittedAt) { this.traineeSubmittedAt = traineeSubmittedAt; }
    public OJTLog.OJTLogStatus getStatus() { return status; }
    public void setStatus(OJTLog.OJTLogStatus status) { this.status = status; }
}
