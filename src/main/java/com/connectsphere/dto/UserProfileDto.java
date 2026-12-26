package com.connectsphere.dto;

import java.time.LocalDateTime;

public class UserProfileDto {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String fullName;
    private String bio;
    private String profilePictureUrl;
    private String coverPhotoUrl;
    private long followersCount;
    private long followingCount;
    private long postsCount;
    private boolean isFollowing;
    private boolean isOwnProfile;
    private LocalDateTime createdAt;

    public UserProfileDto() {
    }

    public UserProfileDto(Long id, String username, String email, String firstName, String lastName, String fullName, String bio, String profilePictureUrl, String coverPhotoUrl, long followersCount, long followingCount, long postsCount, boolean isFollowing, boolean isOwnProfile, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = fullName;
        this.bio = bio;
        this.profilePictureUrl = profilePictureUrl;
        this.coverPhotoUrl = coverPhotoUrl;
        this.followersCount = followersCount;
        this.followingCount = followingCount;
        this.postsCount = postsCount;
        this.isFollowing = isFollowing;
        this.isOwnProfile = isOwnProfile;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getProfilePictureUrl() { return profilePictureUrl; }
    public void setProfilePictureUrl(String profilePictureUrl) { this.profilePictureUrl = profilePictureUrl; }

    public String getCoverPhotoUrl() { return coverPhotoUrl; }
    public void setCoverPhotoUrl(String coverPhotoUrl) { this.coverPhotoUrl = coverPhotoUrl; }

    public long getFollowersCount() { return followersCount; }
    public void setFollowersCount(long followersCount) { this.followersCount = followersCount; }

    public long getFollowingCount() { return followingCount; }
    public void setFollowingCount(long followingCount) { this.followingCount = followingCount; }

    public long getPostsCount() { return postsCount; }
    public void setPostsCount(long postsCount) { this.postsCount = postsCount; }

    public boolean isFollowing() { return isFollowing; }
    public void setFollowing(boolean isFollowing) { this.isFollowing = isFollowing; }

    public boolean isOwnProfile() { return isOwnProfile; }
    public void setOwnProfile(boolean isOwnProfile) { this.isOwnProfile = isOwnProfile; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static UserProfileDtoBuilder builder() {
        return new UserProfileDtoBuilder();
    }

    public static class UserProfileDtoBuilder {
        private Long id;
        private String username;
        private String email;
        private String firstName;
        private String lastName;
        private String fullName;
        private String bio;
        private String profilePictureUrl;
        private String coverPhotoUrl;
        private long followersCount;
        private long followingCount;
        private long postsCount;
        private boolean isFollowing;
        private boolean isOwnProfile;
        private LocalDateTime createdAt;

        public UserProfileDtoBuilder id(Long id) { this.id = id; return this; }
        public UserProfileDtoBuilder username(String username) { this.username = username; return this; }
        public UserProfileDtoBuilder email(String email) { this.email = email; return this; }
        public UserProfileDtoBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public UserProfileDtoBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public UserProfileDtoBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public UserProfileDtoBuilder bio(String bio) { this.bio = bio; return this; }
        public UserProfileDtoBuilder profilePictureUrl(String profilePictureUrl) { this.profilePictureUrl = profilePictureUrl; return this; }
        public UserProfileDtoBuilder coverPhotoUrl(String coverPhotoUrl) { this.coverPhotoUrl = coverPhotoUrl; return this; }
        public UserProfileDtoBuilder followersCount(long followersCount) { this.followersCount = followersCount; return this; }
        public UserProfileDtoBuilder followingCount(long followingCount) { this.followingCount = followingCount; return this; }
        public UserProfileDtoBuilder postsCount(long postsCount) { this.postsCount = postsCount; return this; }
        public UserProfileDtoBuilder isFollowing(boolean isFollowing) { this.isFollowing = isFollowing; return this; }
        public UserProfileDtoBuilder isOwnProfile(boolean isOwnProfile) { this.isOwnProfile = isOwnProfile; return this; }
        public UserProfileDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public UserProfileDto build() {
            return new UserProfileDto(id, username, email, firstName, lastName, fullName, bio, profilePictureUrl, coverPhotoUrl, followersCount, followingCount, postsCount, isFollowing, isOwnProfile, createdAt);
        }
    }
}
