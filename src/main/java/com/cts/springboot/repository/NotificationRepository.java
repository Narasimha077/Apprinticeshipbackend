package com.cts.springboot.repository;

import com.cts.springboot.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUser_UserID(Long userID);

    List<Notification> findByUser_UserIDAndStatus(Long userID, Notification.NotificationStatus status);

    List<Notification> findByCategory(Notification.NotificationCategory category);

    List<Notification> findByStatus(Notification.NotificationStatus status);

    List<Notification> findByUser_UserIDAndCategory(Long userID, Notification.NotificationCategory category);

    long countByUser_UserIDAndStatus(Long userID, Notification.NotificationStatus status);

    @Modifying
    @Transactional
    @Query("UPDATE Notification n SET n.status = 'READ' WHERE n.user.userID = :userId " +
           "AND n.status = 'UNREAD'")
    int markAllReadByUser(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Notification n WHERE n.user.userID = :userId AND n.status = 'DISMISSED'")
    int deleteAllDismissedByUser(@Param("userId") Long userId);
}
