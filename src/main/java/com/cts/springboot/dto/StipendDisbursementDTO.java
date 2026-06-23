package com.cts.springboot.dto;

import com.cts.springboot.model.StipendDisbursement;
import java.math.BigDecimal;
import java.time.LocalDate;

public class StipendDisbursementDTO {
    private Long disbursementID;
    private Long traineeID;
    private Long placementID;
    private Integer month;
    private Integer year;
    private Double attendancePercent;
    private BigDecimal stipendAmount;
    private LocalDate disbursedDate;
    private StipendDisbursement.DisbursementStatus status;

    public StipendDisbursementDTO() {}

    public static StipendDisbursementDTO fromEntity(StipendDisbursement s) {
        StipendDisbursementDTO dto = new StipendDisbursementDTO();
        dto.disbursementID = s.getDisbursementID();
        dto.traineeID = s.getTrainee() != null ? s.getTrainee().getTraineeID() : null;
        dto.placementID = s.getPlacement() != null ? s.getPlacement().getPlacementID() : null;
        dto.month = s.getMonth();
        dto.year = s.getYear();
        dto.attendancePercent = s.getAttendancePercent();
        dto.stipendAmount = s.getStipendAmount();
        dto.disbursedDate = s.getDisbursedDate();
        dto.status = s.getStatus();
        return dto;
    }

    public Long getDisbursementID() { return disbursementID; }
    public void setDisbursementID(Long disbursementID) { this.disbursementID = disbursementID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getPlacementID() { return placementID; }
    public void setPlacementID(Long placementID) { this.placementID = placementID; }
    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Double getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(Double attendancePercent) { this.attendancePercent = attendancePercent; }
    public BigDecimal getStipendAmount() { return stipendAmount; }
    public void setStipendAmount(BigDecimal stipendAmount) { this.stipendAmount = stipendAmount; }
    public LocalDate getDisbursedDate() { return disbursedDate; }
    public void setDisbursedDate(LocalDate disbursedDate) { this.disbursedDate = disbursedDate; }
    public StipendDisbursement.DisbursementStatus getStatus() { return status; }
    public void setStatus(StipendDisbursement.DisbursementStatus status) { this.status = status; }
}
