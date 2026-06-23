package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ojt_attendance_summary")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OJTAttendanceSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placementID", nullable = false)
    private Placement placement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    private Integer month;
    private Integer year;
    private Integer workingDays;
    private Integer daysAttended;
    private Double attendancePercent;
    private Boolean stipendEligible;

    @Enumerated(EnumType.STRING)
    private SummaryStatus status;

    public enum SummaryStatus {
        COMPUTED, APPROVED
    }

    public Long getSummaryID() { return summaryID; }
    public void setSummaryID(Long summaryID) { this.summaryID = summaryID; }
    public Placement getPlacement() { return placement; }
    public void setPlacement(Placement placement) { this.placement = placement; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Integer getWorkingDays() { return workingDays; }
    public void setWorkingDays(Integer workingDays) { this.workingDays = workingDays; }
    public Integer getDaysAttended() { return daysAttended; }
    public void setDaysAttended(Integer daysAttended) { this.daysAttended = daysAttended; }
    public Double getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(Double attendancePercent) { this.attendancePercent = attendancePercent; }
    public Boolean getStipendEligible() { return stipendEligible; }
    public void setStipendEligible(Boolean stipendEligible) { this.stipendEligible = stipendEligible; }
    public SummaryStatus getStatus() { return status; }
    public void setStatus(SummaryStatus status) { this.status = status; }
}
