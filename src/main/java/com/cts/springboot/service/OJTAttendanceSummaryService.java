package com.cts.springboot.service;

import com.cts.springboot.dto.OJTAttendanceSummaryDTO;
import com.cts.springboot.model.OJTAttendanceSummary;
import com.cts.springboot.repository.OJTAttendanceSummaryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OJTAttendanceSummaryService {

    private final OJTAttendanceSummaryRepository summaryRepository;

    public OJTAttendanceSummaryService(OJTAttendanceSummaryRepository summaryRepository) {
        this.summaryRepository = summaryRepository;
    }

    public List<OJTAttendanceSummaryDTO> getAllSummaries() {
        return summaryRepository.findAll().stream()
                .map(OJTAttendanceSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public OJTAttendanceSummaryDTO getSummaryById(Long id) {
        return OJTAttendanceSummaryDTO.fromEntity(getRawSummaryById(id));
    }

    public OJTAttendanceSummary getRawSummaryById(Long id) {
        return summaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Summary not found: " + id));
    }

    public List<OJTAttendanceSummaryDTO> getSummariesByTrainee(Long traineeId) {
        return summaryRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(OJTAttendanceSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OJTAttendanceSummaryDTO> getSummariesByPlacement(Long placementId) {
        return summaryRepository.findByPlacement_PlacementID(placementId).stream()
                .map(OJTAttendanceSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OJTAttendanceSummaryDTO> getSummariesByMonthAndYear(Integer month, Integer year) {
        return summaryRepository.findByMonthAndYear(month, year).stream()
                .map(OJTAttendanceSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<OJTAttendanceSummaryDTO> getStipendEligibleSummaries() {
        return summaryRepository.findByStipendEligible(true).stream()
                .map(OJTAttendanceSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public OJTAttendanceSummaryDTO createSummary(OJTAttendanceSummary s) {
        if (s.getDaysAttended() != null && s.getWorkingDays() != null && s.getWorkingDays() > 0) {
            double pct = (s.getDaysAttended() * 100.0) / s.getWorkingDays();
            s.setAttendancePercent(pct);
            s.setStipendEligible(pct >= 80.0);
        }
        s.setStatus(OJTAttendanceSummary.SummaryStatus.COMPUTED);
        return OJTAttendanceSummaryDTO.fromEntity(summaryRepository.save(s));
    }

    public OJTAttendanceSummaryDTO approveSummary(Long id) {
        OJTAttendanceSummary s = getRawSummaryById(id);
        s.setStatus(OJTAttendanceSummary.SummaryStatus.APPROVED);
        return OJTAttendanceSummaryDTO.fromEntity(summaryRepository.save(s));
    }

    public OJTAttendanceSummaryDTO updateSummary(Long id, OJTAttendanceSummary u) {
        OJTAttendanceSummary e = getRawSummaryById(id);
        e.setMonth(u.getMonth());
        e.setYear(u.getYear());
        e.setWorkingDays(u.getWorkingDays());
        e.setDaysAttended(u.getDaysAttended());
        e.setAttendancePercent(u.getAttendancePercent());
        e.setStipendEligible(u.getStipendEligible());
        e.setStatus(u.getStatus());
        return OJTAttendanceSummaryDTO.fromEntity(summaryRepository.save(e));
    }
}
