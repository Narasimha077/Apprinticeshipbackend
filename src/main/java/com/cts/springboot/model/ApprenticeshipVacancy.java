package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "apprenticeship_vacancy")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApprenticeshipVacancy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vacancyID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employerID", nullable = false)
    private Employer employer;

    private String tradeRequired;
    private Integer vacancyCount;
    private BigDecimal stipendOffered;
    private LocalDate postedDate;
    private Integer filledCount;

    @Enumerated(EnumType.STRING)
    private VacancyStatus status;

    public enum VacancyStatus {
        OPEN, PARTIALLY_FILLED, FILLED, EXPIRED
    }

    public Long getVacancyID() { return vacancyID; }
    public void setVacancyID(Long vacancyID) { this.vacancyID = vacancyID; }
    public Employer getEmployer() { return employer; }
    public void setEmployer(Employer employer) { this.employer = employer; }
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
    public VacancyStatus getStatus() { return status; }
    public void setStatus(VacancyStatus status) { this.status = status; }
}
