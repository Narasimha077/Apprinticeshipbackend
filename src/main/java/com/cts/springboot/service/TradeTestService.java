package com.cts.springboot.service;

import com.cts.springboot.dto.TradeTestDTO;
import com.cts.springboot.model.TradeTest;
import com.cts.springboot.repository.TradeTestRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeTestService {

    private final TradeTestRepository tradeTestRepository;

    public TradeTestService(TradeTestRepository tradeTestRepository) {
        this.tradeTestRepository = tradeTestRepository;
    }

    public List<TradeTestDTO> getAllTests() {
        return tradeTestRepository.findAll().stream()
                .map(TradeTestDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeTestDTO getTestById(Long id) {
        return TradeTestDTO.fromEntity(getRawTestById(id));
    }

    public TradeTest getRawTestById(Long id) {
        return tradeTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TradeTest not found: " + id));
    }

    public List<TradeTestDTO> getTestsByCourse(Long courseId) {
        return tradeTestRepository.findByCourse_CourseID(courseId).stream()
                .map(TradeTestDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestDTO> getTestsByBatch(Long batchId) {
        return tradeTestRepository.findByBatch_BatchID(batchId).stream()
                .map(TradeTestDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestDTO> getTestsByAssessor(Long assessorId) {
        return tradeTestRepository.findByAssessorID(assessorId).stream()
                .map(TradeTestDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeTestDTO> getTestsByStatus(TradeTest.TradeTestStatus status) {
        return tradeTestRepository.findByStatus(status).stream()
                .map(TradeTestDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeTestDTO scheduleTest(TradeTest t) {
        t.setStatus(TradeTest.TradeTestStatus.SCHEDULED);
        return TradeTestDTO.fromEntity(tradeTestRepository.save(t));
    }

    public TradeTestDTO updateTest(Long id, TradeTest u) {
        TradeTest e = getRawTestById(id);
        e.setTestDate(u.getTestDate());
        e.setVenueID(u.getVenueID());
        e.setAssessorID(u.getAssessorID());
        e.setStatus(u.getStatus());
        e.setCourse(u.getCourse());
        e.setBatch(u.getBatch());
        return TradeTestDTO.fromEntity(tradeTestRepository.save(e));
    }

    public TradeTestDTO cancelTest(Long id) {
        TradeTest e = getRawTestById(id);
        e.setStatus(TradeTest.TradeTestStatus.CANCELLED);
        return TradeTestDTO.fromEntity(tradeTestRepository.save(e));
    }

    public void deleteTest(Long id) {
        tradeTestRepository.deleteById(id);
    }
}
