package com.connectsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class PostCreateDto {

    @NotBlank(message = "Post content cannot be empty")
    @Size(max = 5000, message = "Post content cannot exceed 5000 characters")
    private String content;

    private MultipartFile mediaFile;

    public PostCreateDto() {
    }

    public PostCreateDto(String content, MultipartFile mediaFile) {
        this.content = content;
        this.mediaFile = mediaFile;
    }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public MultipartFile getMediaFile() { return mediaFile; }
    public void setMediaFile(MultipartFile mediaFile) { this.mediaFile = mediaFile; }

    public static PostCreateDtoBuilder builder() {
        return new PostCreateDtoBuilder();
    }

    public static class PostCreateDtoBuilder {
        private String content;
        private MultipartFile mediaFile;

        public PostCreateDtoBuilder content(String content) { this.content = content; return this; }
        public PostCreateDtoBuilder mediaFile(MultipartFile mediaFile) { this.mediaFile = mediaFile; return this; }

        public PostCreateDto build() {
            return new PostCreateDto(content, mediaFile);
        }
    }
}
