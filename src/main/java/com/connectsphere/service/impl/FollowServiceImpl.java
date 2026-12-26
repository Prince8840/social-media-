package com.connectsphere.service.impl;

import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.entity.Follower;
import com.connectsphere.entity.User;
import com.connectsphere.enums.NotificationType;
import com.connectsphere.exception.BadRequestException;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.repository.FollowerRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.FollowService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FollowServiceImpl implements FollowService {

    private static final Logger log = LoggerFactory.getLogger(FollowServiceImpl.class);

    private final FollowerRepository followerRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final NotificationService notificationService;

    public FollowServiceImpl(FollowerRepository followerRepository, UserRepository userRepository, UserService userService, NotificationService notificationService) {
        this.followerRepository = followerRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public boolean toggleFollow(String targetUsername, String currentUsername) {
        if (targetUsername.equalsIgnoreCase(currentUsername)) {
            throw new BadRequestException("You cannot follow yourself");
        }

        User follower = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", currentUsername));
        User targetUser = userRepository.findByUsername(targetUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", targetUsername));

        Optional<Follower> existingFollow = followerRepository.findByFollowerAndFollowing(follower, targetUser);

        if (existingFollow.isPresent()) {
            followerRepository.delete(existingFollow.get());
            log.info("User {} unfollowed {}", currentUsername, targetUsername);
            return false;
        } else {
            Follower newFollow = Follower.builder()
                    .follower(follower)
                    .following(targetUser)
                    .build();
            followerRepository.save(newFollow);
            notificationService.createNotification(targetUser, follower, NotificationType.FOLLOW, follower.getId());
            log.info("User {} followed {}", currentUsername, targetUsername);
            return true;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileDto> getFollowers(String username, String currentUsername) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        List<User> followers = followerRepository.findFollowerUsersByUser(user);
        return followers.stream()
                .map(u -> userService.getUserProfile(u.getUsername(), currentUsername))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileDto> getFollowing(String username, String currentUsername) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        List<User> following = followerRepository.findFollowingUsersByUser(user);
        return following.stream()
                .map(u -> userService.getUserProfile(u.getUsername(), currentUsername))
                .toList();
    }
}
