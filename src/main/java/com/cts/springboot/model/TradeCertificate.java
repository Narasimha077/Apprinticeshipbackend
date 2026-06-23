package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "trade_certificate")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeCertificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long certificateID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseID", nullable = false)
    private TradeCourse course;

    @Column(unique = true, nullable = false)
    private String certificateNumber;

    private LocalDate issuedDate;

    @Enumerated(EnumType.STRING)
    private TradeCourse.QualificationLevel qualificationLevel;

    private Long issuedByID;

    @Enumerated(EnumType.STRING)
    private CertificateStatus status;

    public enum CertificateStatus {
        ISSUED, REVOKED
    }

    public Long getCertificateID() { return certificateID; }
    public void setCertificateID(Long certificateID) { this.certificateID = certificateID; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public TradeCourse getCourse() { return course; }
    public void setCourse(TradeCourse course) { this.course = course; }
    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }
    public LocalDate getIssuedDate() { return issuedDate; }
    public void setIssuedDate(LocalDate issuedDate) { this.issuedDate = issuedDate; }
    public TradeCourse.QualificationLevel getQualificationLevel() { return qualificationLevel; }
    public void setQualificationLevel(TradeCourse.QualificationLevel qualificationLevel) { this.qualificationLevel = qualificationLevel; }
    public Long getIssuedByID() { return issuedByID; }
    public void setIssuedByID(Long issuedByID) { this.issuedByID = issuedByID; }
    public CertificateStatus getStatus() { return status; }
    public void setStatus(CertificateStatus status) { this.status = status; }
}
