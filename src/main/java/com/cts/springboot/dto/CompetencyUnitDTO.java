package com.cts.springboot.dto;

import com.cts.springboot.model.CompetencyUnit;

public class CompetencyUnitDTO {
    private Long unitID;
    private Long courseID;
    private String unitName;
    private String unitCode;
    private String performanceCriteria;
    private String evidenceRequired;
    private CompetencyUnit.AssessmentMethod assessmentMethod;
    private CompetencyUnit.UnitStatus status;

    public CompetencyUnitDTO() {}

    public static CompetencyUnitDTO fromEntity(CompetencyUnit u) {
        CompetencyUnitDTO dto = new CompetencyUnitDTO();
        dto.unitID = u.getUnitID();
        dto.courseID = u.getCourse() != null ? u.getCourse().getCourseID() : null;
        dto.unitName = u.getUnitName();
        dto.unitCode = u.getUnitCode();
        dto.performanceCriteria = u.getPerformanceCriteria();
        dto.evidenceRequired = u.getEvidenceRequired();
        dto.assessmentMethod = u.getAssessmentMethod();
        dto.status = u.getStatus();
        return dto;
    }

    public Long getUnitID() { return unitID; }
    public void setUnitID(Long unitID) { this.unitID = unitID; }
    public Long getCourseID() { return courseID; }
    public void setCourseID(Long courseID) { this.courseID = courseID; }
    public String getUnitName() { return unitName; }
    public void setUnitName(String unitName) { this.unitName = unitName; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public String getPerformanceCriteria() { return performanceCriteria; }
    public void setPerformanceCriteria(String performanceCriteria) { this.performanceCriteria = performanceCriteria; }
    public String getEvidenceRequired() { return evidenceRequired; }
    public void setEvidenceRequired(String evidenceRequired) { this.evidenceRequired = evidenceRequired; }
    public CompetencyUnit.AssessmentMethod getAssessmentMethod() { return assessmentMethod; }
    public void setAssessmentMethod(CompetencyUnit.AssessmentMethod assessmentMethod) { this.assessmentMethod = assessmentMethod; }
    public CompetencyUnit.UnitStatus getStatus() { return status; }
    public void setStatus(CompetencyUnit.UnitStatus status) { this.status = status; }
}
