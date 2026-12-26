package com.connectsphere.service;

import com.connectsphere.dto.CommentDto;

import java.util.List;

public interface CommentService {
    CommentDto addComment(Long postId, String content, String username);
    void deleteComment(Long commentId, String username);
    List<CommentDto> getCommentsForPost(Long postId);
}
