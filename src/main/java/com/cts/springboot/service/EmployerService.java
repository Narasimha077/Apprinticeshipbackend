package com.cts.springboot.service;

import com.cts.springboot.dto.EmployerDTO;
import com.cts.springboot.model.Employer;
import com.cts.springboot.repository.EmployerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployerService {

    private final EmployerRepository employerRepository;

    public EmployerService(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    public List<EmployerDTO> getAllEmployers() {
        return employerRepository.findAll().stream()
                .map(EmployerDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public EmployerDTO getEmployerById(Long id) {
        return EmployerDTO.fromEntity(getRawEmployerById(id));
    }

    public Employer getRawEmployerById(Long id) {
        return employerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employer not found: " + id));
    }

    public List<EmployerDTO> getEmployersBySector(String sector) {
        return employerRepository.findByIndustrySector(sector).stream()
                .map(EmployerDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<EmployerDTO> getEmployersByStatus(Employer.EmployerStatus status) {
        return employerRepository.findByStatus(status).stream()
                .map(EmployerDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public EmployerDTO createEmployer(Employer e) {
        return EmployerDTO.fromEntity(employerRepository.save(e));
    }

    public EmployerDTO updateEmployer(Long id, Employer u) {
        Employer e = getRawEmployerById(id);
        e.setCompanyName(u.getCompanyName());
        e.setIndustrySector(u.getIndustrySector());
        e.setAddress(u.getAddress());
        e.setContactPerson(u.getContactPerson());
        e.setApprenticeshipCapacity(u.getApprenticeshipCapacity());
        e.setStatus(u.getStatus());
        return EmployerDTO.fromEntity(employerRepository.save(e));
    }

    public void deleteEmployer(Long id) {
        employerRepository.deleteById(id);
    }
}
