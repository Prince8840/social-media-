package com.connectsphere.service.impl;

import com.connectsphere.dto.CommentDto;
import com.connectsphere.entity.Comment;
import com.connectsphere.entity.Post;
import com.connectsphere.entity.User;
import com.connectsphere.enums.NotificationType;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.exception.UnauthorizedAccessException;
import com.connectsphere.mapper.CommentMapper;
import com.connectsphere.repository.CommentRepository;
import com.connectsphere.repository.PostRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.CommentService;
import com.connectsphere.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private static final Logger log = LoggerFactory.getLogger(CommentServiceImpl.class);

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;
    private final NotificationService notificationService;

    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository, CommentMapper commentMapper, NotificationService notificationService) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.commentMapper = commentMapper;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public CommentDto addComment(Long postId, String content, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        Comment comment = Comment.builder()
                .post(post)
                .author(author)
                .content(content)
                .build();

        Comment savedComment = commentRepository.save(comment);

        post.setCommentCount(post.getCommentCount() + 1);
        postRepository.save(post);

        // Send Notification if commenter is not post author
        if (!author.getId().equals(post.getAuthor().getId())) {
            notificationService.createNotification(post.getAuthor(), author, NotificationType.COMMENT, post.getId());
        }

        log.info("User {} commented on post ID {}", username, postId);
        return commentMapper.toDto(savedComment);
    }

    @Override
    @Transactional
    public void deleteComment(Long commentId, String username) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", commentId));
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        boolean isAdmin = user.getRoles().stream().anyMatch(role -> role.getName().name().equals("ROLE_ADMIN"));

        if (!comment.getAuthor().getUsername().equals(username) && !comment.getPost().getAuthor().getUsername().equals(username) && !isAdmin) {
            throw new UnauthorizedAccessException("You are not authorized to delete this comment");
        }

        Post post = comment.getPost();
        commentRepository.delete(comment);

        if (post.getCommentCount() > 0) {
            post.setCommentCount(post.getCommentCount() - 1);
            postRepository.save(post);
        }
        log.info("Deleted comment ID {} by user {}", commentId, username);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDto> getCommentsForPost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));
        return commentRepository.findByPostOrderByCreatedAtAsc(post).stream()
                .map(commentMapper::toDto)
                .toList();
    }
}
