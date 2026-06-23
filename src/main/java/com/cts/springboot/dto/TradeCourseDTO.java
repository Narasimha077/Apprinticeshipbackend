package com.cts.springboot.dto;

import com.cts.springboot.model.TradeCourse;

public class TradeCourseDTO {
    private Long courseID;
    private String courseName;
    private String tradeCode;
    private String sector;
    private Integer durationWeeks;
    private Integer classroomWeeks;
    private Integer ojtWeeks;
    private TradeCourse.QualificationLevel qualificationLevel;
    private TradeCourse.CourseStatus status;

    public TradeCourseDTO() {}

    public static TradeCourseDTO fromEntity(TradeCourse c) {
        TradeCourseDTO dto = new TradeCourseDTO();
        dto.courseID = c.getCourseID();
        dto.courseName = c.getCourseName();
        dto.tradeCode = c.getTradeCode();
        dto.sector = c.getSector();
        dto.durationWeeks = c.getDurationWeeks();
        dto.classroomWeeks = c.getClassroomWeeks();
        dto.ojtWeeks = c.getOjtWeeks();
        dto.qualificationLevel = c.getQualificationLevel();
        dto.status = c.getStatus();
        return dto;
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
    public TradeCourse.QualificationLevel getQualificationLevel() { return qualificationLevel; }
    public void setQualificationLevel(TradeCourse.QualificationLevel qualificationLevel) { this.qualificationLevel = qualificationLevel; }
    public TradeCourse.CourseStatus getStatus() { return status; }
    public void setStatus(TradeCourse.CourseStatus status) { this.status = status; }
}
