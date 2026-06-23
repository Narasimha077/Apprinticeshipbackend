package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "employer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employerID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    private String companyName;
    private String industrySector;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String contactPerson;
    private Integer apprenticeshipCapacity;
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    private EmployerStatus status;

    public enum EmployerStatus {
        ACTIVE, SUSPENDED, DEREGISTERED
    }

    public Long getEmployerID() { return employerID; }
    public void setEmployerID(Long employerID) { this.employerID = employerID; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getIndustrySector() { return industrySector; }
    public void setIndustrySector(String industrySector) { this.industrySector = industrySector; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
    public Integer getApprenticeshipCapacity() { return apprenticeshipCapacity; }
    public void setApprenticeshipCapacity(Integer apprenticeshipCapacity) { this.apprenticeshipCapacity = apprenticeshipCapacity; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    public EmployerStatus getStatus() { return status; }
    public void setStatus(EmployerStatus status) { this.status = status; }
}