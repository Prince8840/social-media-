package com.connectsphere.mapper;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.NotificationDto;
import com.connectsphere.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationDto toDto(Notification notification) {
        if (notification == null) {
            return null;
        }

        String actorAvatar = notification.getActor().getProfilePictureUrl() != null && !notification.getActor().getProfilePictureUrl().trim().isEmpty()
                ? notification.getActor().getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;

        return NotificationDto.builder()
                .id(notification.getId())
                .actorId(notification.getActor().getId())
                .actorUsername(notification.getActor().getUsername())
                .actorFullName(notification.getActor().getFullName())
                .actorProfilePictureUrl(actorAvatar)
                .type(notification.getType())
                .targetId(notification.getTargetId())
                .isRead(notification.isRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}
