package com.cts.springboot.repository;

import com.cts.springboot.model.ApprenticeshipVacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApprenticeshipVacancyRepository extends JpaRepository<ApprenticeshipVacancy, Long> {

    List<ApprenticeshipVacancy> findByEmployer_EmployerID(Long employerID);

    List<ApprenticeshipVacancy> findByStatus(ApprenticeshipVacancy.VacancyStatus status);

    List<ApprenticeshipVacancy> findByTradeRequired(String tradeRequired);

    List<ApprenticeshipVacancy> findByTradeRequiredAndStatus(String tradeRequired,
            ApprenticeshipVacancy.VacancyStatus status);

    @Query("SELECT v FROM ApprenticeshipVacancy v WHERE v.vacancyCount > v.filledCount AND v.status = 'OPEN'")
    List<ApprenticeshipVacancy> findAvailableVacancies();

    List<ApprenticeshipVacancy> findByEmployer_EmployerIDAndStatus(Long employerID,
            ApprenticeshipVacancy.VacancyStatus status);
}
