package com.cts.springboot.dto;

import com.cts.springboot.model.CourseEnrollment;
import java.time.LocalDate;

public class CourseEnrollmentDTO {
    private Long enrollmentID;
    private Long traineeID;
    private Long courseID;
    private Long batchID;
    private LocalDate enrollmentDate;
    private LocalDate expectedCompletionDate;
    private LocalDate ojtStartDate;
    private CourseEnrollment.EnrollmentStatus status;

    public CourseEnrollmentDTO() {}

    public static CourseEnrollmentDTO fromEntity(CourseEnrollment e) {
        CourseEnrollmentDTO dto = new CourseEnrollmentDTO();
        dto.enrollmentID = e.getEnrollmentID();
        dto.traineeID = e.getTrainee() != null ? e.getTrainee().getTraineeID() : null;
        dto.courseID = e.getCourse() != null ? e.getCourse().getCourseID() : null;
        dto.batchID = e.getBatch() != null ? e.getBatch().getBatchID() : null;
        dto.enrollmentDate = e.getEnrollmentDate();
        dto.expectedCompletionDate = e.getExpectedCompletionDate();
        dto.ojtStartDate = e.getOjtStartDate();
        dto.status = e.getStatus();
        return dto;
    }

    public Long getEnrollmentID() { return enrollmentID; }
    public void setEnrollmentID(Long enrollmentID) { this.enrollmentID = enrollmentID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
    public Long getBatchID() { return batchID; }
    public void setBatchID(Long batchID) { this.batchID = batchID; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public LocalDate getExpectedCompletionDate() { return expectedCompletionDate; }
    public void setExpectedCompletionDate(LocalDate expectedCompletionDate) { this.expectedCompletionDate = expectedCompletionDate; }
    public LocalDate getOjtStartDate() { return ojtStartDate; }
    public void setOjtStartDate(LocalDate ojtStartDate) { this.ojtStartDate = ojtStartDate; }
    public CourseEnrollment.EnrollmentStatus getStatus() { return status; }
    public void setStatus(CourseEnrollment.EnrollmentStatus status) { this.status = status; }
}
