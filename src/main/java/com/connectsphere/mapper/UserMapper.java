package com.connectsphere.mapper;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.AdminUserDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.entity.Role;
import com.connectsphere.entity.User;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserProfileDto toProfileDto(User user, long followersCount, long followingCount, long postsCount, boolean isFollowing, boolean isOwnProfile) {
        if (user == null) {
            return null;
        }

        String avatar = user.getProfilePictureUrl() != null && !user.getProfilePictureUrl().trim().isEmpty()
                ? user.getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;
        if (avatar != null && avatar.contains("default-avatar.png")) {
            avatar = AppConstants.DEFAULT_AVATAR;
        }

        String cover = user.getCoverPhotoUrl() != null && !user.getCoverPhotoUrl().trim().isEmpty()
                ? user.getCoverPhotoUrl() : AppConstants.DEFAULT_COVER;
        if (cover != null && cover.contains("default-cover.png")) {
            cover = AppConstants.DEFAULT_COVER;
        }

        return UserProfileDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profilePictureUrl(avatar)
                .coverPhotoUrl(cover)
                .followersCount(followersCount)
                .followingCount(followingCount)
                .postsCount(postsCount)
                .isFollowing(isFollowing)
                .isOwnProfile(isOwnProfile)
                .createdAt(user.getCreatedAt())
                .build();
    }

    public AdminUserDto toAdminDto(User user) {
        if (user == null) {
            return null;
        }

        String rolesString = user.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.joining(", "));

        return AdminUserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .enabled(user.isEnabled())
                .accountNonLocked(user.isAccountNonLocked())
                .emailVerified(user.isEmailVerified())
                .roles(rolesString)
                .createdAt(user.getCreatedAt())
                .build();
    }
}
