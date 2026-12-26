package com.connectsphere.service.impl;

import com.connectsphere.dto.CommentDto;
import com.connectsphere.dto.PostCreateDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.entity.Post;
import com.connectsphere.entity.User;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.exception.UnauthorizedAccessException;
import com.connectsphere.mapper.CommentMapper;
import com.connectsphere.mapper.PostMapper;
import com.connectsphere.repository.CommentRepository;
import com.connectsphere.repository.FollowerRepository;
import com.connectsphere.repository.LikeRepository;
import com.connectsphere.repository.PostRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.MediaStorageService;
import com.connectsphere.service.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private static final Logger log = LoggerFactory.getLogger(PostServiceImpl.class);

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final FollowerRepository followerRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;
    private final PostMapper postMapper;
    private final CommentMapper commentMapper;
    private final MediaStorageService mediaStorageService;

    public PostServiceImpl(PostRepository postRepository, UserRepository userRepository, FollowerRepository followerRepository, LikeRepository likeRepository, CommentRepository commentRepository, PostMapper postMapper, CommentMapper commentMapper, MediaStorageService mediaStorageService) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.followerRepository = followerRepository;
        this.likeRepository = likeRepository;
        this.commentRepository = commentRepository;
        this.postMapper = postMapper;
        this.commentMapper = commentMapper;
        this.mediaStorageService = mediaStorageService;
    }

    @Override
    @Transactional
    public PostResponseDto createPost(PostCreateDto createDto, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        String mediaUrl = null;
        if (createDto.getMediaFile() != null && !createDto.getMediaFile().isEmpty()) {
            mediaUrl = mediaStorageService.storeFile(createDto.getMediaFile(), author);
        }

        Post post = Post.builder()
                .author(author)
                .content(createDto.getContent())
                .mediaUrl(mediaUrl)
                .likeCount(0)
                .commentCount(0)
                .build();

        Post savedPost = postRepository.save(post);
        log.info("Created post with ID: {} by user: {}", savedPost.getId(), username);
        return mapToResponseDto(savedPost, author);
    }

    @Override
    @Transactional(readOnly = true)
    public PostResponseDto getPostById(Long id, String currentUsername) {
        Post post = getPostEntity(id);
        User currentUser = currentUsername != null ? userRepository.findByUsername(currentUsername).orElse(null) : null;
        return mapToResponseDto(post, currentUser);
    }

    @Override
    @Transactional
    public PostResponseDto updatePost(Long id, PostCreateDto updateDto, String username) {
        Post post = getPostEntity(id);
        if (!post.getAuthor().getUsername().equals(username)) {
            throw new UnauthorizedAccessException("You are not authorized to edit this post");
        }

        post.setContent(updateDto.getContent());
        if (updateDto.getMediaFile() != null && !updateDto.getMediaFile().isEmpty()) {
            String mediaUrl = mediaStorageService.storeFile(updateDto.getMediaFile(), post.getAuthor());
            post.setMediaUrl(mediaUrl);
        }

        Post updatedPost = postRepository.save(post);
        log.info("Updated post ID: {} by user: {}", id, username);
        return mapToResponseDto(updatedPost, post.getAuthor());
    }

    @Override
    @Transactional
    public void deletePost(Long id, String username) {
        Post post = getPostEntity(id);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        boolean isAdmin = user.getRoles().stream().anyMatch(role -> role.getName().name().equals("ROLE_ADMIN"));

        if (!post.getAuthor().getUsername().equals(username) && !isAdmin) {
            throw new UnauthorizedAccessException("You are not authorized to delete this post");
        }

        postRepository.delete(post);
        log.info("Deleted post ID: {} by user: {}", id, username);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostResponseDto> getUserFeed(String username, Pageable pageable) {
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        List<User> followingUsers = followerRepository.findFollowingUsersByUser(currentUser);

        Page<Post> posts;
        if (followingUsers.isEmpty()) {
            posts = postRepository.findAllByOrderByCreatedAtDesc(pageable);
        } else {
            posts = postRepository.findFeedPostsForUser(currentUser, followingUsers, pageable);
        }

        return posts.map(post -> mapToResponseDto(post, currentUser));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostResponseDto> getUserPosts(String profileUsername, String currentUsername, Pageable pageable) {
        User author = userRepository.findByUsername(profileUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", profileUsername));
        User currentUser = currentUsername != null ? userRepository.findByUsername(currentUsername).orElse(null) : null;

        Page<Post> posts = postRepository.findByAuthor(author, pageable);
        return posts.map(post -> mapToResponseDto(post, currentUser));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostResponseDto> searchPosts(String query, String currentUsername, Pageable pageable) {
        User currentUser = currentUsername != null ? userRepository.findByUsername(currentUsername).orElse(null) : null;
        Page<Post> posts = postRepository.searchPosts(query, pageable);
        return posts.map(post -> mapToResponseDto(post, currentUser));
    }

    @Override
    @Transactional(readOnly = true)
    public Post getPostEntity(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
    }

    private PostResponseDto mapToResponseDto(Post post, User currentUser) {
        boolean isLiked = currentUser != null && likeRepository.existsByPostAndUser(post, currentUser);
        List<CommentDto> comments = commentRepository.findByPostOrderByCreatedAtAsc(post).stream()
                .map(commentMapper::toDto)
                .toList();

        return postMapper.toDto(post, isLiked, comments);
    }
}
