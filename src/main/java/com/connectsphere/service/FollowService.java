package com.connectsphere.service;

import com.connectsphere.dto.UserProfileDto;

import java.util.List;

public interface FollowService {
    boolean toggleFollow(String targetUsername, String currentUsername);
    List<UserProfileDto> getFollowers(String username, String currentUsername);
    List<UserProfileDto> getFollowing(String username, String currentUsername);
}
