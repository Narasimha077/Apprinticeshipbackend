package com.cts.springboot.controller;

import com.cts.springboot.dto.StipendDisbursementDTO;
import com.cts.springboot.model.StipendDisbursement;
import com.cts.springboot.service.StipendDisbursementService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stipend-disbursements")
@SecurityRequirement(name = "bearerAuth")
public class StipendDisbursementController {

    private final StipendDisbursementService stipendService;

    public StipendDisbursementController(StipendDisbursementService stipendService) {
        this.stipendService = stipendService;
    }

    @GetMapping
    public ResponseEntity<List<StipendDisbursementDTO>> getAllDisbursements() {
        return ResponseEntity.ok(stipendService.getAllDisbursements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StipendDisbursementDTO> getDisbursementById(@PathVariable Long id) {
        return ResponseEntity.ok(stipendService.getDisbursementById(id));
    }

    @GetMapping("/trainee/{traineeId}")
    public ResponseEntity<List<StipendDisbursementDTO>> getByTrainee(@PathVariable Long traineeId) {
        return ResponseEntity.ok(stipendService.getDisbursementsByTrainee(traineeId));
    }

    @GetMapping("/placement/{placementId}")
    public ResponseEntity<List<StipendDisbursementDTO>> getByPlacement(@PathVariable Long placementId) {
        return ResponseEntity.ok(stipendService.getDisbursementsByPlacement(placementId));
    }

    @GetMapping("/month")
    public ResponseEntity<List<StipendDisbursementDTO>> getByMonth(
            @RequestParam Integer month, @RequestParam Integer year) {
        return ResponseEntity.ok(stipendService.getDisbursementsByMonthAndYear(month, year));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<StipendDisbursementDTO>> getByStatus(@PathVariable StipendDisbursement.DisbursementStatus status) {
        return ResponseEntity.ok(stipendService.getDisbursementsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<StipendDisbursementDTO> createDisbursement(@RequestBody StipendDisbursement d) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stipendService.createDisbursement(d));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<StipendDisbursementDTO> approve(@PathVariable Long id) {
        return ResponseEntity.ok(stipendService.approveDisbursement(id));
    }

    @PutMapping("/{id}/disburse")
    public ResponseEntity<StipendDisbursementDTO> disburse(@PathVariable Long id) {
        return ResponseEntity.ok(stipendService.markDisbursed(id));
    }

    @PutMapping("/{id}/withhold")
    public ResponseEntity<StipendDisbursementDTO> withhold(@PathVariable Long id) {
        return ResponseEntity.ok(stipendService.withholdDisbursement(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StipendDisbursementDTO> updateDisbursement(@PathVariable Long id, @RequestBody StipendDisbursement d) {
        return ResponseEntity.ok(stipendService.updateDisbursement(id, d));
    }
}
