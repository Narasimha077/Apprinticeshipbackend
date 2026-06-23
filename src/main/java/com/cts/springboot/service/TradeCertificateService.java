package com.cts.springboot.service;

import com.cts.springboot.dto.TradeCertificateDTO;
import com.cts.springboot.model.TradeCertificate;
import com.cts.springboot.repository.TradeCertificateRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeCertificateService {

    private final TradeCertificateRepository certificateRepository;

    public TradeCertificateService(TradeCertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    public List<TradeCertificateDTO> getAllCertificates() {
        return certificateRepository.findAll().stream()
                .map(TradeCertificateDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeCertificateDTO getCertificateById(Long id) {
        return TradeCertificateDTO.fromEntity(getRawCertificateById(id));
    }

    public TradeCertificate getRawCertificateById(Long id) {
        return certificateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found: " + id));
    }

    public List<TradeCertificateDTO> getCertificatesByTrainee(Long traineeId) {
        return certificateRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(TradeCertificateDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeCertificateDTO> getCertificatesByCourse(Long courseId) {
        return certificateRepository.findByCourse_CourseID(courseId).stream()
                .map(TradeCertificateDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeCertificateDTO getCertificateByNumber(String num) {
        return TradeCertificateDTO.fromEntity(certificateRepository.findByCertificateNumber(num)
                .orElseThrow(() -> new RuntimeException("Certificate not found: " + num)));
    }

    public List<TradeCertificateDTO> getCertificatesByStatus(TradeCertificate.CertificateStatus status) {
        return certificateRepository.findByStatus(status).stream()
                .map(TradeCertificateDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeCertificateDTO issueCertificate(TradeCertificate c) {
        c.setStatus(TradeCertificate.CertificateStatus.ISSUED);
        return TradeCertificateDTO.fromEntity(certificateRepository.save(c));
    }

    public TradeCertificateDTO revokeCertificate(Long id) {
        TradeCertificate e = getRawCertificateById(id);
        e.setStatus(TradeCertificate.CertificateStatus.REVOKED);
        return TradeCertificateDTO.fromEntity(certificateRepository.save(e));
    }

    public TradeCertificateDTO updateCertificate(Long id, TradeCertificate u) {
        TradeCertificate e = getRawCertificateById(id);
        e.setCertificateNumber(u.getCertificateNumber());
        e.setIssuedDate(u.getIssuedDate());
        e.setQualificationLevel(u.getQualificationLevel());
        e.setIssuedByID(u.getIssuedByID());
        e.setStatus(u.getStatus());
        e.setTrainee(u.getTrainee());
        e.setCourse(u.getCourse());
        return TradeCertificateDTO.fromEntity(certificateRepository.save(e));
    }
}
