package com.cts.springboot.service;

import com.cts.springboot.dto.TradeCourseDTO;
import com.cts.springboot.model.TradeCourse;
import com.cts.springboot.repository.TradeCourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeCourseService {

    private final TradeCourseRepository tradeCourseRepository;

    public TradeCourseService(TradeCourseRepository tradeCourseRepository) {
        this.tradeCourseRepository = tradeCourseRepository;
    }

    public List<TradeCourseDTO> getAllCourses() {
        return tradeCourseRepository.findAll().stream()
                .map(TradeCourseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeCourseDTO getCourseById(Long id) {
        return TradeCourseDTO.fromEntity(getRawCourseById(id));
    }

    public TradeCourse getRawCourseById(Long id) {
        return tradeCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TradeCourse not found: " + id));
    }

    public List<TradeCourseDTO> getCoursesBySector(String sector) {
        return tradeCourseRepository.findBySector(sector).stream()
                .map(TradeCourseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TradeCourseDTO> getCoursesByStatus(TradeCourse.CourseStatus status) {
        return tradeCourseRepository.findByStatus(status).stream()
                .map(TradeCourseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TradeCourseDTO createCourse(TradeCourse c) {
        return TradeCourseDTO.fromEntity(tradeCourseRepository.save(c));
    }

    public TradeCourseDTO updateCourse(Long id, TradeCourse u) {
        TradeCourse e = getRawCourseById(id);
        e.setCourseName(u.getCourseName());
        e.setTradeCode(u.getTradeCode());
        e.setSector(u.getSector());
        e.setDurationWeeks(u.getDurationWeeks());
        e.setClassroomWeeks(u.getClassroomWeeks());
        e.setOjtWeeks(u.getOjtWeeks());
        e.setQualificationLevel(u.getQualificationLevel());
        e.setStatus(u.getStatus());
        return TradeCourseDTO.fromEntity(tradeCourseRepository.save(e));
    }

    public void deleteCourse(Long id) {
        tradeCourseRepository.deleteById(id);
    }
}
