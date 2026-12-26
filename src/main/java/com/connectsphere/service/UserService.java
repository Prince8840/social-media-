package com.connectsphere.service;

import com.connectsphere.dto.*;
import com.connectsphere.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User registerUser(RegisterRequestDto registerDto);
    User findByUsername(String username);
    User findById(Long id);
    UserProfileDto getUserProfile(String username, String currentUsername);
    UserProfileDto updateProfile(String username, ProfileEditDto editDto);
    void changePassword(String username, PasswordChangeDto passwordDto);
    Page<UserProfileDto> searchUsers(String query, String currentUsername, Pageable pageable);
    java.util.List<UserProfileDto> getAllUsersExcept(String currentUsername);
}
