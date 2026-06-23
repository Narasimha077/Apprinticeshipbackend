package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ojt_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OJTLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placementID", nullable = false)
    private Placement placement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    private LocalDate logDate;

    @Column(columnDefinition = "TEXT")
    private String tasksPerformed;

    private Double hoursWorked;
    private LocalDateTime traineeSubmittedAt;

    @Enumerated(EnumType.STRING)
    private OJTLogStatus status;

    public enum OJTLogStatus {
        SUBMITTED, SUPERVISOR_CONFIRMED, REJECTED
    }

    public Long getLogID() { return logID; }
    public void setLogID(Long logID) { this.logID = logID; }
    public Placement getPlacement() { return placement; }
    public void setPlacement(Placement placement) { this.placement = placement; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }
    public String getTasksPerformed() { return tasksPerformed; }
    public void setTasksPerformed(String tasksPerformed) { this.tasksPerformed = tasksPerformed; }
    public Double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(Double hoursWorked) { this.hoursWorked = hoursWorked; }
    public LocalDateTime getTraineeSubmittedAt() { return traineeSubmittedAt; }
    public void setTraineeSubmittedAt(LocalDateTime traineeSubmittedAt) { this.traineeSubmittedAt = traineeSubmittedAt; }
    public OJTLogStatus getStatus() { return status; }
    public void setStatus(OJTLogStatus status) { this.status = status; }
}
