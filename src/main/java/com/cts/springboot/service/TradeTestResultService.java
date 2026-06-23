package com.cts.springboot.service;

import com.cts.springboot.dto.TradeTestResultDTO;
import com.cts.springboot.model.TradeTestResult;
import com.cts.springboot.repository.TradeTestResultRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeTestResultService {

    private final TradeTestResultRepository tradeTestResultRepository;

    public TradeTestResultService(TradeTestResultRepository tradeTestResultRepository) {
        this.tradeTestResultRepository = tradeTestResultRepository;
    }

    public List<TradeTestResultDTO> getAllResults() {
        return tradeTestResultRepository.findAll().stream()
                .map(TradeTestResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeTestResultDTO getResultById(Long id) {
        return TradeTestResultDTO.fromEntity(getRawResultById(id));
    }

    public TradeTestResult getRawResultById(Long id) {
        return tradeTestResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TradeTestResult not found: " + id));
    }

    public List<TradeTestResultDTO> getResultsByTest(Long testId) {
        return tradeTestResultRepository.findByTradeTest_TestID(testId).stream()
                .map(TradeTestResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestResultDTO> getResultsByTrainee(Long traineeId) {
        return tradeTestResultRepository.findByTrainee_TraineeID(traineeId).stream()
                .map(TradeTestResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestResultDTO> getResultsByOutcome(TradeTestResult.OverallOutcome outcome) {
        return tradeTestResultRepository.findByOverallOutcome(outcome).stream()
                .map(TradeTestResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestResultDTO> getReassessmentRequired() {
        return tradeTestResultRepository.findByReassessmentRequired(true).stream()
                .map(TradeTestResultDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeTestResultDTO createResult(TradeTestResult r) {
        r.setStatus(TradeTestResult.ResultStatus.DRAFT);
        if (r.getOverallOutcome() == TradeTestResult.OverallOutcome.FAIL) {
            r.setReassessmentRequired(true);
        }
        return TradeTestResultDTO.fromEntity(tradeTestResultRepository.save(r));
    }

    public TradeTestResultDTO publishResult(Long id) {
        TradeTestResult e = getRawResultById(id);
        e.setStatus(TradeTestResult.ResultStatus.PUBLISHED);
        e.setPublishedDate(LocalDate.now());
        return TradeTestResultDTO.fromEntity(tradeTestResultRepository.save(e));
    }

    public TradeTestResultDTO updateResult(Long id, TradeTestResult u) {
        TradeTestResult e = getRawResultById(id);
        e.setOverallOutcome(u.getOverallOutcome());
        e.setReassessmentRequired(u.getReassessmentRequired());
        e.setPublishedDate(u.getPublishedDate());
        e.setStatus(u.getStatus());
        e.setTradeTest(u.getTradeTest());
        e.setTrainee(u.getTrainee());
        return TradeTestResultDTO.fromEntity(tradeTestResultRepository.save(e));
    }

    public void deleteResult(Long id) {
        tradeTestResultRepository.deleteById(id);
    }
}
