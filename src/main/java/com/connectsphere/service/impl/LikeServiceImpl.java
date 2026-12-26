package com.connectsphere.service.impl;

import com.connectsphere.entity.Like;
import com.connectsphere.entity.Post;
import com.connectsphere.entity.User;
import com.connectsphere.enums.NotificationType;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.repository.LikeRepository;
import com.connectsphere.repository.PostRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.LikeService;
import com.connectsphere.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class LikeServiceImpl implements LikeService {

    private static final Logger log = LoggerFactory.getLogger(LikeServiceImpl.class);

    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public LikeServiceImpl(LikeRepository likeRepository, PostRepository postRepository, UserRepository userRepository, NotificationService notificationService) {
        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public boolean toggleLike(Long postId, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        Optional<Like> existingLike = likeRepository.findByPostAndUser(post, user);

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
            postRepository.save(post);
            log.info("User {} un-liked post ID {}", username, postId);
            return false;
        } else {
            Like newLike = Like.builder()
                    .post(post)
                    .user(user)
                    .build();
            likeRepository.save(newLike);
            post.setLikeCount(post.getLikeCount() + 1);
            postRepository.save(post);

            if (!user.getId().equals(post.getAuthor().getId())) {
                notificationService.createNotification(post.getAuthor(), user, NotificationType.LIKE, post.getId());
            }

            log.info("User {} liked post ID {}", username, postId);
            return true;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isPostLikedByUser(Long postId, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        return likeRepository.existsByPostAndUser(post, user);
    }
}
