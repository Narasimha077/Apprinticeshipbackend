package com.cts.springboot.repository;

import com.cts.springboot.model.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long> {

    Optional<Employer> findByUser_UserID(Long userID);

    List<Employer> findByIndustrySector(String industrySector);

    List<Employer> findByStatus(Employer.EmployerStatus status);

    List<Employer> findByIndustrySectorAndStatus(String industrySector, Employer.EmployerStatus status);

    List<Employer> findByCompanyNameContainingIgnoreCase(String companyName);

    boolean existsByCompanyName(String companyName);
}