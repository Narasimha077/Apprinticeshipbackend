package com.cts.springboot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "competency_unit")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompetencyUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long unitID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseID", nullable = false)
    private TradeCourse course;

    private String unitName;
    private String unitCode;

    @Column(columnDefinition = "TEXT")
    private String performanceCriteria;

    @Column(columnDefinition = "TEXT")
    private String evidenceRequired;

    @Enumerated(EnumType.STRING)
    private AssessmentMethod assessmentMethod;

    @Enumerated(EnumType.STRING)
    private UnitStatus status;

    public enum AssessmentMethod {
        PRACTICAL, WRITTEN, OBSERVATION, PORTFOLIO
    }

    public enum UnitStatus {
        ACTIVE, INACTIVE
    }

    public Long getUnitID() { return unitID; }
    public void setUnitID(Long unitID) { this.unitID = unitID; }
    public TradeCourse getCourse() { return course; }
    public void setCourse(TradeCourse course) { this.course = course; }
    public String getUnitName() { return unitName; }
    public void setUnitName(String unitName) { this.unitName = unitName; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public String getPerformanceCriteria() { return performanceCriteria; }
    public void setPerformanceCriteria(String performanceCriteria) { this.performanceCriteria = performanceCriteria; }
    public String getEvidenceRequired() { return evidenceRequired; }
    public void setEvidenceRequired(String evidenceRequired) { this.evidenceRequired = evidenceRequired; }
    public AssessmentMethod getAssessmentMethod() { return assessmentMethod; }
    public void setAssessmentMethod(AssessmentMethod assessmentMethod) { this.assessmentMethod = assessmentMethod; }
    public UnitStatus getStatus() { return status; }
    public void setStatus(UnitStatus status) { this.status = status; }
}
