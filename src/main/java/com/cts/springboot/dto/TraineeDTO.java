package com.cts.springboot.dto;

import com.cts.springboot.model.Trainee;
import java.time.LocalDate;

public class TraineeDTO {
    private Long traineeID;
    private Long userID;
    private String name;
    private LocalDate dateOfBirth;
    private String gender;
    private String educationLevel;
    private String address;
    private String phone;
    private String emergencyContact;
    private Trainee.TraineeStatus status;

    public TraineeDTO() {}

    public static TraineeDTO fromEntity(Trainee t) {
        TraineeDTO dto = new TraineeDTO();
        dto.traineeID = t.getTraineeID();
        dto.userID = t.getUser() != null ? t.getUser().getUserID() : null;
        dto.name = t.getName();
        dto.dateOfBirth = t.getDateOfBirth();
        dto.gender = t.getGender();
        dto.educationLevel = t.getEducationLevel();
        dto.address = t.getAddress();
        dto.phone = t.getPhone();
        dto.emergencyContact = t.getEmergencyContact();
        dto.status = t.getStatus();
        return dto;
    }

    public Long getTraineeID() { return traineeID; }
    public void setTraineeID(Long traineeID) { this.traineeID = traineeID; }
    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    public Trainee.TraineeStatus getStatus() { return status; }
    public void setStatus(Trainee.TraineeStatus status) { this.status = status; }
}
