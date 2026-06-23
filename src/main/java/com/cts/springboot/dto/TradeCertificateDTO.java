package com.cts.springboot.dto;

import com.cts.springboot.model.TradeCertificate;
import com.cts.springboot.model.TradeCourse;
import java.time.LocalDate;

public class TradeCertificateDTO {
    private Long certificateID;
    private Long traineeID;
    private Long courseID;
    private String certificateNumber;
    private LocalDate issuedDate;
    private TradeCourse.QualificationLevel qualificationLevel;
    private Long issuedByID;
    private TradeCertificate.CertificateStatus status;

    public TradeCertificateDTO() {}

    public static TradeCertificateDTO fromEntity(TradeCertificate c) {
        TradeCertificateDTO dto = new TradeCertificateDTO();
        dto.certificateID = c.getCertificateID();
        dto.traineeID = c.getTrainee() != null ? c.getTrainee().getTraineeID() : null;
        dto.courseID = c.getCourse() != null ? c.getCourse().getCourseID() : null;
        dto.certificateNumber = c.getCertificateNumber();
        dto.issuedDate = c.getIssuedDate();
        dto.qualificationLevel = c.getQualificationLevel();
        dto.issuedByID = c.getIssuedByID();
        dto.status = c.getStatus();
        return dto;
    }

    public Long getCertificateID() { return certificateID; }
    public void setCertificateID(Long certificateID) { this.certificateID = certificateID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }
    public LocalDate getIssuedDate() { return issuedDate; }
    public void setIssuedDate(LocalDate issuedDate) { this.issuedDate = issuedDate; }
    public TradeCourse.QualificationLevel getQualificationLevel() { return qualificationLevel; }
    public void setQualificationLevel(TradeCourse.QualificationLevel qualificationLevel) { this.qualificationLevel = qualificationLevel; }
    public Long getIssuedByID() { return issuedByID; }
    public void setIssuedByID(Long issuedByID) { this.issuedByID = issuedByID; }
    public TradeCertificate.CertificateStatus getStatus() { return status; }
    public void setStatus(TradeCertificate.CertificateStatus status) { this.status = status; }
}
