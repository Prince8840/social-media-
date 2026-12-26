package com.connectsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class MessageDto {
    private Long id;
    private Long recipientId;

    @NotBlank(message = "Message content cannot be empty")
    @Size(max = 2000, message = "Message cannot exceed 2000 characters")
    private String content;

    private Long senderId;
    private String senderUsername;
    private String senderFullName;
    private String senderProfilePictureUrl;

    private String recipientUsername;
    private String recipientFullName;
    private String recipientProfilePictureUrl;

    private boolean isRead;
    private LocalDateTime createdAt;

    public MessageDto() {
    }

    public MessageDto(Long id, Long recipientId, String content, Long senderId, String senderUsername, String senderFullName, String senderProfilePictureUrl, String recipientUsername, String recipientFullName, String recipientProfilePictureUrl, boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.recipientId = recipientId;
        this.content = content;
        this.senderId = senderId;
        this.senderUsername = senderUsername;
        this.senderFullName = senderFullName;
        this.senderProfilePictureUrl = senderProfilePictureUrl;
        this.recipientUsername = recipientUsername;
        this.recipientFullName = recipientFullName;
        this.recipientProfilePictureUrl = recipientProfilePictureUrl;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRecipientId() { return recipientId; }
    public void setRecipientId(Long recipientId) { this.recipientId = recipientId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }

    public String getSenderUsername() { return senderUsername; }
    public void setSenderUsername(String senderUsername) { this.senderUsername = senderUsername; }

    public String getSenderFullName() { return senderFullName; }
    public void setSenderFullName(String senderFullName) { this.senderFullName = senderFullName; }

    public String getSenderProfilePictureUrl() { return senderProfilePictureUrl; }
    public void setSenderProfilePictureUrl(String senderProfilePictureUrl) { this.senderProfilePictureUrl = senderProfilePictureUrl; }

    public String getRecipientUsername() { return recipientUsername; }
    public void setRecipientUsername(String recipientUsername) { this.recipientUsername = recipientUsername; }

    public String getRecipientFullName() { return recipientFullName; }
    public void setRecipientFullName(String recipientFullName) { this.recipientFullName = recipientFullName; }

    public String getRecipientProfilePictureUrl() { return recipientProfilePictureUrl; }
    public void setRecipientProfilePictureUrl(String recipientProfilePictureUrl) { this.recipientProfilePictureUrl = recipientProfilePictureUrl; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean isRead) { this.isRead = isRead; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static MessageDtoBuilder builder() {
        return new MessageDtoBuilder();
    }

    public static class MessageDtoBuilder {
        private Long id;
        private Long recipientId;
        private String content;
        private Long senderId;
        private String senderUsername;
        private String senderFullName;
        private String senderProfilePictureUrl;
        private String recipientUsername;
        private String recipientFullName;
        private String recipientProfilePictureUrl;
        private boolean isRead;
        private LocalDateTime createdAt;

        public MessageDtoBuilder id(Long id) { this.id = id; return this; }
        public MessageDtoBuilder recipientId(Long recipientId) { this.recipientId = recipientId; return this; }
        public MessageDtoBuilder content(String content) { this.content = content; return this; }
        public MessageDtoBuilder senderId(Long senderId) { this.senderId = senderId; return this; }
        public MessageDtoBuilder senderUsername(String senderUsername) { this.senderUsername = senderUsername; return this; }
        public MessageDtoBuilder senderFullName(String senderFullName) { this.senderFullName = senderFullName; return this; }
        public MessageDtoBuilder senderProfilePictureUrl(String senderProfilePictureUrl) { this.senderProfilePictureUrl = senderProfilePictureUrl; return this; }
        public MessageDtoBuilder recipientUsername(String recipientUsername) { this.recipientUsername = recipientUsername; return this; }
        public MessageDtoBuilder recipientFullName(String recipientFullName) { this.recipientFullName = recipientFullName; return this; }
        public MessageDtoBuilder recipientProfilePictureUrl(String recipientProfilePictureUrl) { this.recipientProfilePictureUrl = recipientProfilePictureUrl; return this; }
        public MessageDtoBuilder isRead(boolean isRead) { this.isRead = isRead; return this; }
        public MessageDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public MessageDto build() {
            return new MessageDto(id, recipientId, content, senderId, senderUsername, senderFullName, senderProfilePictureUrl, recipientUsername, recipientFullName, recipientProfilePictureUrl, isRead, createdAt);
        }
    }
}
