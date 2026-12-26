package com.connectsphere.service;

import com.connectsphere.dto.NotificationDto;
import com.connectsphere.entity.User;
import com.connectsphere.enums.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface NotificationService {
    void createNotification(User recipient, User actor, NotificationType type, Long targetId);
    List<NotificationDto> getUserNotifications(String username);
    Page<NotificationDto> getUserNotificationsPaged(String username, Pageable pageable);
    long getUnreadNotificationCount(String username);
    void markAsRead(Long notificationId, String username);
    void markAllAsRead(String username);
}
