package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "course_enrollment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseID", nullable = false)
    private TradeCourse course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batchID", nullable = false)
    private TrainingBatch batch;

    private LocalDate enrollmentDate;
    private LocalDate expectedCompletionDate;
    private LocalDate ojtStartDate;

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus status;

    public enum EnrollmentStatus {
        ENROLLED, OJT_IN_PROGRESS, ASSESSMENT_PENDING, COMPLETED, WITHDRAWN
    }

    public Long getEnrollmentID() { return enrollmentID; }
    public void setEnrollmentID(Long enrollmentID) { this.enrollmentID = enrollmentID; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public TradeCourse getCourse() { return course; }
    public void setCourse(TradeCourse course) { this.course = course; }
    public TrainingBatch getBatch() { return batch; }
    public void setBatch(TrainingBatch batch) { this.batch = batch; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public LocalDate getExpectedCompletionDate() { return expectedCompletionDate; }
    public void setExpectedCompletionDate(LocalDate expectedCompletionDate) { this.expectedCompletionDate = expectedCompletionDate; }
    public LocalDate getOjtStartDate() { return ojtStartDate; }
    public void setOjtStartDate(LocalDate ojtStartDate) { this.ojtStartDate = ojtStartDate; }
    public EnrollmentStatus getStatus() { return status; }
    public void setStatus(EnrollmentStatus status) { this.status = status; }
}
