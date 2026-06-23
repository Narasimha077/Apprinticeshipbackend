package com.cts.springboot.dto;

import com.cts.springboot.model.AuditLog;
import java.time.LocalDateTime;

public class AuditLogDTO {
    private Long auditID;
    private Long userID;
    private String action;
    private String module;
    private LocalDateTime timestamp;

    public AuditLogDTO() {}

    public static AuditLogDTO fromEntity(AuditLog a) {
        AuditLogDTO dto = new AuditLogDTO();
        dto.auditID = a.getAuditID();
        dto.userID = a.getUserID();
        dto.action = a.getAction();
        dto.module = a.getModule();
        dto.timestamp = a.getTimestamp();
        return dto;
    }

    public Long getAuditID() { return auditID; }
    public void setAuditID(Long auditID) { this.auditID = auditID; }
    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
