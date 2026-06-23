package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "stipend_disbursement")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StipendDisbursement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long disbursementID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placementID", nullable = false)
    private Placement placement;

    private Integer month;
    private Integer year;
    private Double attendancePercent;
    private BigDecimal stipendAmount;
    private LocalDate disbursedDate;

    @Enumerated(EnumType.STRING)
    private DisbursementStatus status;

    public enum DisbursementStatus {
        PENDING, APPROVED, DISBURSED, WITHHELD
    }

    public Long getDisbursementID() { return disbursementID; }
    public void setDisbursementID(Long disbursementID) { this.disbursementID = disbursementID; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public Placement getPlacement() { return placement; }
    public void setPlacement(Placement placement) { this.placement = placement; }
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
    public DisbursementStatus getStatus() { return status; }
    public void setStatus(DisbursementStatus status) { this.status = status; }
}
