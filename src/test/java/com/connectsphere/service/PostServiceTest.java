package com.connectsphere.service;

import com.connectsphere.dto.PostCreateDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.entity.Post;
import com.connectsphere.entity.User;
import com.connectsphere.exception.UnauthorizedAccessException;
import com.connectsphere.mapper.CommentMapper;
import com.connectsphere.mapper.PostMapper;
import com.connectsphere.repository.*;
import com.connectsphere.service.impl.PostServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private FollowerRepository followerRepository;

    @Mock
    private LikeRepository likeRepository;

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private PostMapper postMapper;

    @Mock
    private CommentMapper commentMapper;

    @Mock
    private MediaStorageService mediaStorageService;

    @InjectMocks
    private PostServiceImpl postService;

    private User author;
    private Post post;
    private PostCreateDto createDto;

    @BeforeEach
    void setUp() {
        author = User.builder().id(1L).username("john_doe").firstName("John").lastName("Doe").build();
        post = Post.builder().id(100L).author(author).content("Hello ConnectSphere").likeCount(0).commentCount(0).build();
        createDto = PostCreateDto.builder().content("Hello ConnectSphere").build();
    }

    @Test
    @DisplayName("Should successfully create a post")
    void createPost_Success() {
        when(userRepository.findByUsername("john_doe")).thenReturn(Optional.of(author));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        PostResponseDto dto = PostResponseDto.builder().id(100L).content("Hello ConnectSphere").authorUsername("john_doe").build();
        when(commentRepository.findByPostOrderByCreatedAtAsc(post)).thenReturn(Collections.emptyList());
        when(postMapper.toDto(eq(post), anyBoolean(), anyList())).thenReturn(dto);

        PostResponseDto result = postService.createPost(createDto, "john_doe");

        assertNotNull(result);
        assertEquals(100L, result.getId());
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    @DisplayName("Should throw UnauthorizedAccessException when unauthorized user tries to delete post")
    void deletePost_Unauthorized_ThrowsException() {
        User otherUser = User.builder().id(2L).username("other_user").roles(Collections.emptySet()).build();
        when(postRepository.findById(100L)).thenReturn(Optional.of(post));
        when(userRepository.findByUsername("other_user")).thenReturn(Optional.of(otherUser));

        assertThrows(UnauthorizedAccessException.class, () -> postService.deletePost(100L, "other_user"));
        verify(postRepository, never()).delete(any(Post.class));
    }
}
