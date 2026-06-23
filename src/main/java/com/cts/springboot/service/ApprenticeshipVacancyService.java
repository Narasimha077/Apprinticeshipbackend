package com.cts.springboot.service;

import com.cts.springboot.dto.ApprenticeshipVacancyDTO;
import com.cts.springboot.model.ApprenticeshipVacancy;
import com.cts.springboot.repository.ApprenticeshipVacancyRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApprenticeshipVacancyService {

    private final ApprenticeshipVacancyRepository vacancyRepository;

    public ApprenticeshipVacancyService(ApprenticeshipVacancyRepository vacancyRepository) {
        this.vacancyRepository = vacancyRepository;
    }

    public List<ApprenticeshipVacancyDTO> getAllVacancies() {
        return vacancyRepository.findAll().stream()
                .map(ApprenticeshipVacancyDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ApprenticeshipVacancyDTO getVacancyById(Long id) {
        return ApprenticeshipVacancyDTO.fromEntity(getRawVacancyById(id));
    }

    public ApprenticeshipVacancy getRawVacancyById(Long id) {
        return vacancyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found: " + id));
    }

    public List<ApprenticeshipVacancyDTO> getVacanciesByEmployer(Long employerId) {
        return vacancyRepository.findByEmployer_EmployerID(employerId).stream()
                .map(ApprenticeshipVacancyDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<ApprenticeshipVacancyDTO> getVacanciesByStatus(ApprenticeshipVacancy.VacancyStatus status) {
        return vacancyRepository.findByStatus(status).stream()
                .map(ApprenticeshipVacancyDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<ApprenticeshipVacancyDTO> getVacanciesByTrade(String trade) {
        return vacancyRepository.findByTradeRequired(trade).stream()
                .map(ApprenticeshipVacancyDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ApprenticeshipVacancyDTO createVacancy(ApprenticeshipVacancy v) {
        return ApprenticeshipVacancyDTO.fromEntity(vacancyRepository.save(v));
    }

    public ApprenticeshipVacancyDTO updateVacancy(Long id, ApprenticeshipVacancy u) {
        ApprenticeshipVacancy e = getRawVacancyById(id);
        e.setTradeRequired(u.getTradeRequired());
        e.setVacancyCount(u.getVacancyCount());
        e.setStipendOffered(u.getStipendOffered());
        e.setFilledCount(u.getFilledCount());
        e.setStatus(u.getStatus());
        e.setEmployer(u.getEmployer());
        return ApprenticeshipVacancyDTO.fromEntity(vacancyRepository.save(e));
    }

    public void deleteVacancy(Long id) {
        vacancyRepository.deleteById(id);
    }
}
