package com.cts.springboot.dto;

import com.cts.springboot.model.Employer;
import java.time.LocalDate;

public class EmployerDTO {
    private Long employerID;
    private String companyName;
    private String industrySector;
    private String address;
    private String contactPerson;
    private Integer apprenticeshipCapacity;
    private LocalDate registrationDate;
    private Employer.EmployerStatus status;

    public EmployerDTO() {}

    public static EmployerDTO fromEntity(Employer e) {
        EmployerDTO dto = new EmployerDTO();
        dto.employerID = e.getEmployerID();
        dto.companyName = e.getCompanyName();
        dto.industrySector = e.getIndustrySector();
        dto.address = e.getAddress();
        dto.contactPerson = e.getContactPerson();
        dto.apprenticeshipCapacity = e.getApprenticeshipCapacity();
        dto.registrationDate = e.getRegistrationDate();
        dto.status = e.getStatus();
        return dto;
    }

    public Long getEmployerID() { return employerID; }
    public void setEmployerID(Long employerID) { this.employerID = employerID; }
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
    public Employer.EmployerStatus getStatus() { return status; }
    public void setStatus(Employer.EmployerStatus status) { this.status = status; }
}
