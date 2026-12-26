package com.connectsphere.service;

import com.connectsphere.dto.PostCreateDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostService {
    PostResponseDto createPost(PostCreateDto createDto, String username);
    PostResponseDto getPostById(Long id, String currentUsername);
    PostResponseDto updatePost(Long id, PostCreateDto updateDto, String username);
    void deletePost(Long id, String username);
    Page<PostResponseDto> getUserFeed(String username, Pageable pageable);
    Page<PostResponseDto> getUserPosts(String profileUsername, String currentUsername, Pageable pageable);
    Page<PostResponseDto> searchPosts(String query, String currentUsername, Pageable pageable);
    Post getPostEntity(Long id);
}
