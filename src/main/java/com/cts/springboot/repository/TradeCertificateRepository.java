package com.cts.springboot.repository;

import com.cts.springboot.model.TradeCertificate;
import com.cts.springboot.model.TradeCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TradeCertificateRepository extends JpaRepository<TradeCertificate, Long> {

    List<TradeCertificate> findByTrainee_TraineeID(Long traineeID);

    List<TradeCertificate> findByCourse_CourseID(Long courseID);

    Optional<TradeCertificate> findByCertificateNumber(String certificateNumber);

    List<TradeCertificate> findByStatus(TradeCertificate.CertificateStatus status);

    List<TradeCertificate> findByQualificationLevel(TradeCourse.QualificationLevel qualificationLevel);

    Optional<TradeCertificate> findByTrainee_TraineeIDAndCourse_CourseID(Long traineeID, Long courseID);

    boolean existsByCertificateNumber(String certificateNumber);

    long countByCourse_CourseIDAndStatus(Long courseID, TradeCertificate.CertificateStatus status);
}
