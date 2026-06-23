package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "placement")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Placement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placementID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "traineeID", nullable = false)
    private Trainee trainee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacancyID", nullable = false)
    private ApprenticeshipVacancy vacancy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employerID", nullable = false)
    private Employer employer;

    private LocalDate placementDate;
    private String supervisorName;
    private String supervisorPhone;

    @Enumerated(EnumType.STRING)
    private PlacementStatus status;

    public enum PlacementStatus {
        ACTIVE, COMPLETED, TERMINATED
    }

    public Long getPlacementID() { return placementID; }
    public void setPlacementID(Long placementID) { this.placementID = placementID; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public ApprenticeshipVacancy getVacancy() { return vacancy; }
    public void setVacancy(ApprenticeshipVacancy vacancy) { this.vacancy = vacancy; }
    public Employer getEmployer() { return employer; }
    public void setEmployer(Employer employer) { this.employer = employer; }
    public LocalDate getPlacementDate() { return placementDate; }
    public void setPlacementDate(LocalDate placementDate) { this.placementDate = placementDate; }
    public String getSupervisorName() { return supervisorName; }
    public void setSupervisorName(String supervisorName) { this.supervisorName = supervisorName; }
    public String getSupervisorPhone() { return supervisorPhone; }
    public void setSupervisorPhone(String supervisorPhone) { this.supervisorPhone = supervisorPhone; }
    public PlacementStatus getStatus() { return status; }
    public void setStatus(PlacementStatus status) { this.status = status; }
}
