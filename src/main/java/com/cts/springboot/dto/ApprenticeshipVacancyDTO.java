package com.cts.springboot.dto;

import com.cts.springboot.model.ApprenticeshipVacancy;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ApprenticeshipVacancyDTO {
    private Long vacancyID;
    private Long employerID;
    private String tradeRequired;
    private Integer vacancyCount;
    private BigDecimal stipendOffered;
    private LocalDate postedDate;
    private Integer filledCount;
    private ApprenticeshipVacancy.VacancyStatus status;

    public ApprenticeshipVacancyDTO() {}

    public static ApprenticeshipVacancyDTO fromEntity(ApprenticeshipVacancy v) {
        ApprenticeshipVacancyDTO dto = new ApprenticeshipVacancyDTO();
        dto.vacancyID = v.getVacancyID();
        dto.employerID = v.getEmployer() != null ? v.getEmployer().getEmployerID() : null;
        dto.tradeRequired = v.getTradeRequired();
        dto.vacancyCount = v.getVacancyCount();
        dto.stipendOffered = v.getStipendOffered();
        dto.postedDate = v.getPostedDate();
        dto.filledCount = v.getFilledCount();
        dto.status = v.getStatus();
        return dto;
    }

    public Long getVacancyID() { return vacancyID; }
    public void setVacancyID(Long vacancyID) { this.vacancyID = vacancyID; }
    public Long getEmployerID() { return employerID; }
    public void setEmployerID(Long employerID) { this.employerID = employerID; }
    public String getTradeRequired() { return tradeRequired; }
    public void setTradeRequired(String tradeRequired) { this.tradeRequired = tradeRequired; }
    public Integer getVacancyCount() { return vacancyCount; }
    public void setVacancyCount(Integer vacancyCount) { this.vacancyCount = vacancyCount; }
    public BigDecimal getStipendOffered() { return stipendOffered; }
    public void setStipendOffered(BigDecimal stipendOffered) { this.stipendOffered = stipendOffered; }
    public LocalDate getPostedDate() { return postedDate; }
    public void setPostedDate(LocalDate postedDate) { this.postedDate = postedDate; }
    public Integer getFilledCount() { return filledCount; }
    public void setFilledCount(Integer filledCount) { this.filledCount = filledCount; }
    public ApprenticeshipVacancy.VacancyStatus getStatus() { return status; }
    public void setStatus(ApprenticeshipVacancy.VacancyStatus status) { this.status = status; }
}
