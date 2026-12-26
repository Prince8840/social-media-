package com.connectsphere.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequestDto {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    @Pattern(regexp = "^[a-zA-Z0-9._]+$", message = "Username can only contain letters, numbers, dots, and underscores")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 100, message = "Password must be at least 6 characters long")
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    private String lastName;

    public RegisterRequestDto() {
    }

    public RegisterRequestDto(String username, String email, String password, String confirmPassword, String firstName, String lastName) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public static RegisterRequestDtoBuilder builder() {
        return new RegisterRequestDtoBuilder();
    }

    public static class RegisterRequestDtoBuilder {
        private String username;
        private String email;
        private String password;
        private String confirmPassword;
        private String firstName;
        private String lastName;

        public RegisterRequestDtoBuilder username(String username) { this.username = username; return this; }
        public RegisterRequestDtoBuilder email(String email) { this.email = email; return this; }
        public RegisterRequestDtoBuilder password(String password) { this.password = password; return this; }
        public RegisterRequestDtoBuilder confirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; return this; }
        public RegisterRequestDtoBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public RegisterRequestDtoBuilder lastName(String lastName) { this.lastName = lastName; return this; }

        public RegisterRequestDto build() {
            return new RegisterRequestDto(username, email, password, confirmPassword, firstName, lastName);
        }
    }
}
