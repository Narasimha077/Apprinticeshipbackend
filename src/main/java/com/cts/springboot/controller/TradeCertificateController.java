package com.cts.springboot.controller;

import com.cts.springboot.dto.TradeCertificateDTO;
import com.cts.springboot.model.TradeCertificate;
import com.cts.springboot.service.TradeCertificateService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@SecurityRequirement(name = "bearerAuth")
public class TradeCertificateController {

    private final TradeCertificateService certificateService;

    public TradeCertificateController(TradeCertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @GetMapping
    public ResponseEntity<List<TradeCertificateDTO>> getAllCertificates() {
        return ResponseEntity.ok(certificateService.getAllCertificates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeCertificateDTO> getCertificateById(@PathVariable Long id) {
        return ResponseEntity.ok(certificateService.getCertificateById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<TradeCertificateDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(certificateService.getCertificatesByTrainee(traineeId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<TradeCertificateDTO>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(certificateService.getCertificatesByCourse(courseId));
    }

    @GetMapping("/number/{certificateNumber}")
    public ResponseEntity<TradeCertificateDTO> getByNumber(@PathVariable String certificateNumber) {
        return ResponseEntity.ok(certificateService.getCertificateByNumber(certificateNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TradeCertificateDTO>> getByStatus(@PathVariable TradeCertificate.CertificateStatus status) {
        return ResponseEntity.ok(certificateService.getCertificatesByStatus(status));
    }

    @PostMapping
    public ResponseEntity<TradeCertificateDTO> issueCertificate(@RequestBody TradeCertificate c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(certificateService.issueCertificate(c));
    }

    @PutMapping("/{id}/revoke")
    public ResponseEntity<TradeCertificateDTO> revokeCertificate(@PathVariable Long id) {
        return ResponseEntity.ok(certificateService.revokeCertificate(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeCertificateDTO> updateCertificate(@PathVariable Long id, @RequestBody TradeCertificate c) {
        return ResponseEntity.ok(certificateService.updateCertificate(id, c));
    }
}
