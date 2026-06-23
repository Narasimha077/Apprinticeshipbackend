package com.cts.springboot.dto;

import com.cts.springboot.model.Notification;
import java.time.LocalDateTime;

public class NotificationDTO {
    private Long notificationID;
    private Long userID;
    private String message;
    private Notification.NotificationCategory category;
    private Notification.NotificationStatus status;
    private LocalDateTime createdDate;

    public NotificationDTO() {}

    public static NotificationDTO fromEntity(Notification n) {
        NotificationDTO dto = new NotificationDTO();
        dto.notificationID = n.getNotificationID();
        dto.userID = n.getUser() != null ? n.getUser().getUserID() : null;
        dto.message = n.getMessage();
        dto.category = n.getCategory();
        dto.status = n.getStatus();
        dto.createdDate = n.getCreatedDate();
        return dto;
    }

    public Long getNotificationID() { return notificationID; }
    public void setNotificationID(Long notificationID) { this.notificationID = notificationID; }
    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Notification.NotificationCategory getCategory() { return category; }
    public void setCategory(Notification.NotificationCategory category) { this.category = category; }
    public Notification.NotificationStatus getStatus() { return status; }
    public void setStatus(Notification.NotificationStatus status) { this.status = status; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
