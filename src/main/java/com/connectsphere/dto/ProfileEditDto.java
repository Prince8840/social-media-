package com.connectsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class ProfileEditDto {

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    private String lastName;

    @Size(max = 500, message = "Bio cannot exceed 500 characters")
    private String bio;

    private MultipartFile profileImage;
    private MultipartFile coverImage;

    public ProfileEditDto() {
    }

    public ProfileEditDto(String firstName, String lastName, String bio, MultipartFile profileImage, MultipartFile coverImage) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.profileImage = profileImage;
        this.coverImage = coverImage;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public MultipartFile getProfileImage() { return profileImage; }
    public void setProfileImage(MultipartFile profileImage) { this.profileImage = profileImage; }

    public MultipartFile getCoverImage() { return coverImage; }
    public void setCoverImage(MultipartFile coverImage) { this.coverImage = coverImage; }

    public static ProfileEditDtoBuilder builder() {
        return new ProfileEditDtoBuilder();
    }

    public static class ProfileEditDtoBuilder {
        private String firstName;
        private String lastName;
        private String bio;
        private MultipartFile profileImage;
        private MultipartFile coverImage;

        public ProfileEditDtoBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public ProfileEditDtoBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public ProfileEditDtoBuilder bio(String bio) { this.bio = bio; return this; }
        public ProfileEditDtoBuilder profileImage(MultipartFile profileImage) { this.profileImage = profileImage; return this; }
        public ProfileEditDtoBuilder coverImage(MultipartFile coverImage) { this.coverImage = coverImage; return this; }

        public ProfileEditDto build() {
            return new ProfileEditDto(firstName, lastName, bio, profileImage, coverImage);
        }
    }
}
