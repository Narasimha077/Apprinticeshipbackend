package com.cts.springboot.service;

import com.cts.springboot.dto.NotificationDTO;
import com.cts.springboot.model.Notification;
import com.cts.springboot.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<NotificationDTO> getAllNotifications() {
        return notificationRepository.findAll().stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public NotificationDTO getNotificationById(Long id) {
        return NotificationDTO.fromEntity(getRawNotificationById(id));
    }

    public Notification getRawNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found: " + id));
    }

    public List<NotificationDTO> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUser_UserID(userId).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<NotificationDTO> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUser_UserIDAndStatus(userId, Notification.NotificationStatus.UNREAD).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<NotificationDTO> getNotificationsByCategory(Notification.NotificationCategory category) {
        return notificationRepository.findByCategory(category).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public NotificationDTO createNotification(Notification n) {
        n.setStatus(Notification.NotificationStatus.UNREAD);
        n.setCreatedDate(LocalDateTime.now());
        return NotificationDTO.fromEntity(notificationRepository.save(n));
    }

    public NotificationDTO markAsRead(Long id) {
        Notification n = getRawNotificationById(id);
        n.setStatus(Notification.NotificationStatus.READ);
        return NotificationDTO.fromEntity(notificationRepository.save(n));
    }

    public NotificationDTO dismissNotification(Long id) {
        Notification n = getRawNotificationById(id);
        n.setStatus(Notification.NotificationStatus.DISMISSED);
        return NotificationDTO.fromEntity(notificationRepository.save(n));
    }

    public void markAllAsRead(Long userId) {
        List<Notification> list = notificationRepository.findByUser_UserIDAndStatus(userId, Notification.NotificationStatus.UNREAD);
        list.forEach(n -> n.setStatus(Notification.NotificationStatus.READ));
        notificationRepository.saveAll(list);
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
