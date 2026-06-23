package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trade_course")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseID;

    private String courseName;
    private String tradeCode;
    private String sector;
    private Integer durationWeeks;
    private Integer classroomWeeks;
    private Integer ojtWeeks;

    @Enumerated(EnumType.STRING)
    private QualificationLevel qualificationLevel;

    @Enumerated(EnumType.STRING)
    private CourseStatus status;

    public enum QualificationLevel {
        LEVEL1, LEVEL2, LEVEL3, LEVEL4
    }

    public enum CourseStatus {
        ACTIVE, DISCONTINUED
    }

    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getTradeCode() { return tradeCode; }
    public void setTradeCode(String tradeCode) { this.tradeCode = tradeCode; }
    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }
    public Integer getDurationWeeks() { return durationWeeks; }
    public void setDurationWeeks(Integer durationWeeks) { this.durationWeeks = durationWeeks; }
    public Integer getClassroomWeeks() { return classroomWeeks; }
    public void setClassroomWeeks(Integer classroomWeeks) { this.classroomWeeks = classroomWeeks; }
    public Integer getOjtWeeks() { return ojtWeeks; }
    public void setOjtWeeks(Integer ojtWeeks) { this.ojtWeeks = ojtWeeks; }
    public QualificationLevel getQualificationLevel() { return qualificationLevel; }
    public void setQualificationLevel(QualificationLevel qualificationLevel) { this.qualificationLevel = qualificationLevel; }
    public CourseStatus getStatus() { return status; }
    public void setStatus(CourseStatus status) { this.status = status; }
}
