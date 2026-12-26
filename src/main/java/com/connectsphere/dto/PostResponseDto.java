package com.connectsphere.dto;

import java.time.LocalDateTime;
import java.util.List;

public class PostResponseDto {
    private Long id;
    private String content;
    private String mediaUrl;
    private int likeCount;
    private int commentCount;
    private boolean likedByCurrentUser;
    private Long authorId;
    private String authorUsername;
    private String authorFullName;
    private String authorProfilePictureUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CommentDto> comments;

    public PostResponseDto() {
    }

    public PostResponseDto(Long id, String content, String mediaUrl, int likeCount, int commentCount, boolean likedByCurrentUser, Long authorId, String authorUsername, String authorFullName, String authorProfilePictureUrl, LocalDateTime createdAt, LocalDateTime updatedAt, List<CommentDto> comments) {
        this.id = id;
        this.content = content;
        this.mediaUrl = mediaUrl;
        this.likeCount = likeCount;
        this.commentCount = commentCount;
        this.likedByCurrentUser = likedByCurrentUser;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.authorFullName = authorFullName;
        this.authorProfilePictureUrl = authorProfilePictureUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.comments = comments;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }

    public int getLikeCount() { return likeCount; }
    public void setLikeCount(int likeCount) { this.likeCount = likeCount; }

    public int getCommentCount() { return commentCount; }
    public void setCommentCount(int commentCount) { this.commentCount = commentCount; }

    public boolean isLikedByCurrentUser() { return likedByCurrentUser; }
    public void setLikedByCurrentUser(boolean likedByCurrentUser) { this.likedByCurrentUser = likedByCurrentUser; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }

    public String getAuthorFullName() { return authorFullName; }
    public void setAuthorFullName(String authorFullName) { this.authorFullName = authorFullName; }

    public String getAuthorProfilePictureUrl() { return authorProfilePictureUrl; }
    public void setAuthorProfilePictureUrl(String authorProfilePictureUrl) { this.authorProfilePictureUrl = authorProfilePictureUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<CommentDto> getComments() { return comments; }
    public void setComments(List<CommentDto> comments) { this.comments = comments; }

    public static PostResponseDtoBuilder builder() {
        return new PostResponseDtoBuilder();
    }

    public static class PostResponseDtoBuilder {
        private Long id;
        private String content;
        private String mediaUrl;
        private int likeCount;
        private int commentCount;
        private boolean likedByCurrentUser;
        private Long authorId;
        private String authorUsername;
        private String authorFullName;
        private String authorProfilePictureUrl;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<CommentDto> comments;

        public PostResponseDtoBuilder id(Long id) { this.id = id; return this; }
        public PostResponseDtoBuilder content(String content) { this.content = content; return this; }
        public PostResponseDtoBuilder mediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; return this; }
        public PostResponseDtoBuilder likeCount(int likeCount) { this.likeCount = likeCount; return this; }
        public PostResponseDtoBuilder commentCount(int commentCount) { this.commentCount = commentCount; return this; }
        public PostResponseDtoBuilder likedByCurrentUser(boolean likedByCurrentUser) { this.likedByCurrentUser = likedByCurrentUser; return this; }
        public PostResponseDtoBuilder authorId(Long authorId) { this.authorId = authorId; return this; }
        public PostResponseDtoBuilder authorUsername(String authorUsername) { this.authorUsername = authorUsername; return this; }
        public PostResponseDtoBuilder authorFullName(String authorFullName) { this.authorFullName = authorFullName; return this; }
        public PostResponseDtoBuilder authorProfilePictureUrl(String authorProfilePictureUrl) { this.authorProfilePictureUrl = authorProfilePictureUrl; return this; }
        public PostResponseDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public PostResponseDtoBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public PostResponseDtoBuilder comments(List<CommentDto> comments) { this.comments = comments; return this; }

        public PostResponseDto build() {
            return new PostResponseDto(id, content, mediaUrl, likeCount, commentCount, likedByCurrentUser, authorId, authorUsername, authorFullName, authorProfilePictureUrl, createdAt, updatedAt, comments);
        }
    }
}
