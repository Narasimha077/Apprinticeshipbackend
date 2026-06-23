package com.cts.springboot.exception;

public class StipendNotEligibleException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long traineeId;
    private final Integer month;
    private final Integer year;
    private final Double attendancePercent;

    public StipendNotEligibleException(Long traineeId, Integer month, Integer year, Double attendancePercent) {
        super(String.format(
                "Trainee '%d' is not eligible for stipend in %d/%d. Attendance: %.2f%% (minimum 80%% required)",
                traineeId, month, year, attendancePercent));
        this.traineeId = traineeId;
        this.month = month;
        this.year = year;
        this.attendancePercent = attendancePercent;
    }

    public Long getTraineeId() { return traineeId; }
    public Integer getMonth() { return month; }
    public Integer getYear() { return year; }
    public Double getAttendancePercent() { return attendancePercent; }
}
