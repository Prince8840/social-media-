package com.connectsphere.service;

import com.connectsphere.dto.MessageDto;
import com.connectsphere.dto.UserProfileDto;

import java.util.List;

public interface MessageService {
    MessageDto sendMessage(MessageDto messageDto, String senderUsername);
    List<MessageDto> getConversation(String username1, String username2);
    List<UserProfileDto> getRecentChatPartners(String username);
    long getUnreadMessageCount(String username);
    void markConversationAsRead(String currentUsername, String partnerUsername);
}
