package com.cts.springboot.dto;

import com.cts.springboot.model.Placement;
import java.time.LocalDate;

public class PlacementDTO {
    private Long placementID;
    private Long traineeID;
    private Long vacancyID;
    private Long employerID;
    private LocalDate placementDate;
    private String supervisorName;
    private String supervisorPhone;
    private Placement.PlacementStatus status;

    public PlacementDTO() {}

    public static PlacementDTO fromEntity(Placement p) {
        PlacementDTO dto = new PlacementDTO();
        dto.placementID = p.getPlacementID();
        dto.traineeID = p.getTrainee() != null ? p.getTrainee().getTraineeID() : null;
        dto.vacancyID = p.getVacancy() != null ? p.getVacancy().getVacancyID() : null;
        dto.employerID = p.getEmployer() != null ? p.getEmployer().getEmployerID() : null;
        dto.placementDate = p.getPlacementDate();
        dto.supervisorName = p.getSupervisorName();
        dto.supervisorPhone = p.getSupervisorPhone();
        dto.status = p.getStatus();
        return dto;
    }

    public Long getPlacementID() { return placementID; }
    public void setPlacementID(Long placementID) { this.placementID = placementID; }
    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getVacancyID() { return vacancyID; }
    public void setVacancyID(Long vacancyID) { this.vacancyID = vacancyID; }
    public Long getEmployerID() { return employerID; }
    public void setEmployerID(Long employerID) { this.employerID = employerID; }
    public LocalDate getPlacementDate() { return placementDate; }
    public void setPlacementDate(LocalDate placementDate) { this.placementDate = placementDate; }
    public String getSupervisorName() { return supervisorName; }
    public void setSupervisorName(String supervisorName) { this.supervisorName = supervisorName; }
    public String getSupervisorPhone() { return supervisorPhone; }
    public void setSupervisorPhone(String supervisorPhone) { this.supervisorPhone = supervisorPhone; }
    public Placement.PlacementStatus getStatus() { return status; }
    public void setStatus(Placement.PlacementStatus status) { this.status = status; }
}
