package com.connectsphere.dto;

import com.connectsphere.enums.NotificationType;

import java.time.LocalDateTime;

public class NotificationDto {
    private Long id;
    private Long actorId;
    private String actorUsername;
    private String actorFullName;
    private String actorProfilePictureUrl;
    private NotificationType type;
    private Long targetId;
    private boolean isRead;
    private LocalDateTime createdAt;

    public NotificationDto() {
    }

    public NotificationDto(Long id, Long actorId, String actorUsername, String actorFullName, String actorProfilePictureUrl, NotificationType type, Long targetId, boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.actorId = actorId;
        this.actorUsername = actorUsername;
        this.actorFullName = actorFullName;
        this.actorProfilePictureUrl = actorProfilePictureUrl;
        this.type = type;
        this.targetId = targetId;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getActorId() { return actorId; }
    public void setActorId(Long actorId) { this.actorId = actorId; }

    public String getActorUsername() { return actorUsername; }
    public void setActorUsername(String actorUsername) { this.actorUsername = actorUsername; }

    public String getActorFullName() { return actorFullName; }
    public void setActorFullName(String actorFullName) { this.actorFullName = actorFullName; }

    public String getActorProfilePictureUrl() { return actorProfilePictureUrl; }
    public void setActorProfilePictureUrl(String actorProfilePictureUrl) { this.actorProfilePictureUrl = actorProfilePictureUrl; }

    public NotificationType getType() { return type; }
    public void setType(NotificationType type) { this.type = type; }

    public Long getTargetId() { return targetId; }
    public void setTargetId(Long targetId) { this.targetId = targetId; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean isRead) { this.isRead = isRead; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static NotificationDtoBuilder builder() {
        return new NotificationDtoBuilder();
    }

    public static class NotificationDtoBuilder {
        private Long id;
        private Long actorId;
        private String actorUsername;
        private String actorFullName;
        private String actorProfilePictureUrl;
        private NotificationType type;
        private Long targetId;
        private boolean isRead;
        private LocalDateTime createdAt;

        public NotificationDtoBuilder id(Long id) { this.id = id; return this; }
        public NotificationDtoBuilder actorId(Long actorId) { this.actorId = actorId; return this; }
        public NotificationDtoBuilder actorUsername(String actorUsername) { this.actorUsername = actorUsername; return this; }
        public NotificationDtoBuilder actorFullName(String actorFullName) { this.actorFullName = actorFullName; return this; }
        public NotificationDtoBuilder actorProfilePictureUrl(String actorProfilePictureUrl) { this.actorProfilePictureUrl = actorProfilePictureUrl; return this; }
        public NotificationDtoBuilder type(NotificationType type) { this.type = type; return this; }
        public NotificationDtoBuilder targetId(Long targetId) { this.targetId = targetId; return this; }
        public NotificationDtoBuilder isRead(boolean isRead) { this.isRead = isRead; return this; }
        public NotificationDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public NotificationDto build() {
            return new NotificationDto(id, actorId, actorUsername, actorFullName, actorProfilePictureUrl, type, targetId, isRead, createdAt);
        }
    }
}
