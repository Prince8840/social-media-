package com.connectsphere.service;

public interface LikeService {
    boolean toggleLike(Long postId, String username);
    boolean isPostLikedByUser(Long postId, String username);
}
