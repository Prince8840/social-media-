package com.connectsphere.mapper;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.MessageDto;
import com.connectsphere.entity.Message;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public MessageDto toDto(Message message) {
        if (message == null) {
            return null;
        }

        String senderAvatar = message.getSender().getProfilePictureUrl() != null && !message.getSender().getProfilePictureUrl().trim().isEmpty()
                ? message.getSender().getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;

        String recipientAvatar = message.getRecipient().getProfilePictureUrl() != null && !message.getRecipient().getProfilePictureUrl().trim().isEmpty()
                ? message.getRecipient().getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;

        return MessageDto.builder()
                .id(message.getId())
                .recipientId(message.getRecipient().getId())
                .content(message.getContent())
                .senderId(message.getSender().getId())
                .senderUsername(message.getSender().getUsername())
                .senderFullName(message.getSender().getFullName())
                .senderProfilePictureUrl(senderAvatar)
                .recipientUsername(message.getRecipient().getUsername())
                .recipientFullName(message.getRecipient().getFullName())
                .recipientProfilePictureUrl(recipientAvatar)
                .isRead(message.isRead())
                .createdAt(message.getCreatedAt())
                .build();
    }
}
