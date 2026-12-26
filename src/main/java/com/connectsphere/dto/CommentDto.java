package com.connectsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CommentDto {
    private Long id;
    private Long postId;

    @NotBlank(message = "Comment text cannot be empty")
    @Size(max = 1000, message = "Comment cannot exceed 1000 characters")
    private String content;

    private Long authorId;
    private String authorUsername;
    private String authorFullName;
    private String authorProfilePictureUrl;
    private LocalDateTime createdAt;

    public CommentDto() {
    }

    public CommentDto(Long id, Long postId, String content, Long authorId, String authorUsername, String authorFullName, String authorProfilePictureUrl, LocalDateTime createdAt) {
        this.id = id;
        this.postId = postId;
        this.content = content;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.authorFullName = authorFullName;
        this.authorProfilePictureUrl = authorProfilePictureUrl;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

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

    public static CommentDtoBuilder builder() {
        return new CommentDtoBuilder();
    }

    public static class CommentDtoBuilder {
        private Long id;
        private Long postId;
        private String content;
        private Long authorId;
        private String authorUsername;
        private String authorFullName;
        private String authorProfilePictureUrl;
        private LocalDateTime createdAt;

        public CommentDtoBuilder id(Long id) { this.id = id; return this; }
        public CommentDtoBuilder postId(Long postId) { this.postId = postId; return this; }
        public CommentDtoBuilder content(String content) { this.content = content; return this; }
        public CommentDtoBuilder authorId(Long authorId) { this.authorId = authorId; return this; }
        public CommentDtoBuilder authorUsername(String authorUsername) { this.authorUsername = authorUsername; return this; }
        public CommentDtoBuilder authorFullName(String authorFullName) { this.authorFullName = authorFullName; return this; }
        public CommentDtoBuilder authorProfilePictureUrl(String authorProfilePictureUrl) { this.authorProfilePictureUrl = authorProfilePictureUrl; return this; }
        public CommentDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public CommentDto build() {
            return new CommentDto(id, postId, content, authorId, authorUsername, authorFullName, authorProfilePictureUrl, createdAt);
        }
    }
}
