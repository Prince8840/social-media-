package com.connectsphere.service.impl;

import com.connectsphere.dto.MessageDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.entity.Message;
import com.connectsphere.entity.User;
import com.connectsphere.enums.NotificationType;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.mapper.MessageMapper;
import com.connectsphere.repository.MessageRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    private static final Logger log = LoggerFactory.getLogger(MessageServiceImpl.class);

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final MessageMapper messageMapper;
    private final UserService userService;
    private final NotificationService notificationService;

    public MessageServiceImpl(MessageRepository messageRepository, UserRepository userRepository, MessageMapper messageMapper, UserService userService, NotificationService notificationService) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.messageMapper = messageMapper;
        this.userService = userService;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public MessageDto sendMessage(MessageDto messageDto, String senderUsername) {
        User sender = userRepository.findByUsername(senderUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", senderUsername));

        User recipient;
        if (messageDto.getRecipientId() != null) {
            recipient = userRepository.findById(messageDto.getRecipientId())
                    .orElseThrow(() -> new ResourceNotFoundException("User", "id", messageDto.getRecipientId()));
        } else if (messageDto.getRecipientUsername() != null) {
            recipient = userRepository.findByUsername(messageDto.getRecipientUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("User", "username", messageDto.getRecipientUsername()));
        } else {
            throw new IllegalArgumentException("Recipient must be specified");
        }

        Message message = Message.builder()
                .sender(sender)
                .recipient(recipient)
                .content(messageDto.getContent())
                .isRead(false)
                .build();

        Message savedMessage = messageRepository.save(message);

        notificationService.createNotification(recipient, sender, NotificationType.MESSAGE, savedMessage.getId());

        log.info("Message sent from {} to {}", senderUsername, recipient.getUsername());
        return messageMapper.toDto(savedMessage);
    }

    @Override
    @Transactional
    public List<MessageDto> getConversation(String username1, String username2) {
        User user1 = userRepository.findByUsername(username1)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username1));
        User user2 = userRepository.findByUsername(username2)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username2));

        List<Message> messages = messageRepository.findConversation(user1, user2);

        // Mark messages from user2 to user1 as read
        markConversationAsRead(username1, username2);

        return messages.stream()
                .map(messageMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileDto> getRecentChatPartners(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        List<User> partners = messageRepository.findRecentConversationPartners(user);
        return partners.stream()
                .map(partner -> userService.getUserProfile(partner.getUsername(), username))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadMessageCount(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        return messageRepository.countByRecipientAndIsReadFalse(user);
    }

    @Override
    @Transactional
    public void markConversationAsRead(String currentUsername, String partnerUsername) {
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", currentUsername));
        User partner = userRepository.findByUsername(partnerUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", partnerUsername));

        List<Message> unreadMessages = messageRepository.findConversation(currentUser, partner).stream()
                .filter(m -> m.getRecipient().getId().equals(currentUser.getId()) && !m.isRead())
                .toList();

        if (!unreadMessages.isEmpty()) {
            unreadMessages.forEach(m -> m.setRead(true));
            messageRepository.saveAll(unreadMessages);
        }
    }
}
