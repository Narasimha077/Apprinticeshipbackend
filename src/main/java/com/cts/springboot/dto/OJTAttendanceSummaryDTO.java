package com.cts.springboot.dto;

import com.cts.springboot.model.OJTAttendanceSummary;

public class OJTAttendanceSummaryDTO {
    private Long summaryID;
    private Long placementID;
    private Long traineeID;
    private Integer month;
    private Integer year;
    private Integer workingDays;
    private Integer daysAttended;
    private Double attendancePercent;
    private Boolean stipendEligible;
    private OJTAttendanceSummary.SummaryStatus status;

    public OJTAttendanceSummaryDTO() {}

    public static OJTAttendanceSummaryDTO fromEntity(OJTAttendanceSummary s) {
        OJTAttendanceSummaryDTO dto = new OJTAttendanceSummaryDTO();
        dto.summaryID = s.getSummaryID();
        dto.placementID = s.getPlacement() != null ? s.getPlacement().getPlacementID() : null;
        dto.traineeID = s.getTrainee() != null ? s.getTrainee().getTraineeID() : null;
        dto.month = s.getMonth();
        dto.year = s.getYear();
        dto.workingDays = s.getWorkingDays();
        dto.daysAttended = s.getDaysAttended();
        dto.attendancePercent = s.getAttendancePercent();
        dto.stipendEligible = s.getStipendEligible();
        dto.status = s.getStatus();
        return dto;
    }

    public Long getSummaryID() { return summaryID; }
    public void setSummaryID(Long summaryID) { this.summaryID = summaryID; }
    public Long getPlacementID() { return placementID; }
    public void setPlacementID(Long placementID) { this.placementID = placementID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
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
    public OJTAttendanceSummary.SummaryStatus getStatus() { return status; }
    public void setStatus(OJTAttendanceSummary.SummaryStatus status) { this.status = status; }
}
