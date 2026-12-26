package com.connectsphere.dto;

import java.time.LocalDateTime;

public class AdminUserDto {
    private Long id;
    private String username;
    private String email;
    private String fullName;
    private boolean enabled;
    private boolean accountNonLocked;
    private boolean emailVerified;
    private String roles;
    private LocalDateTime createdAt;

    public AdminUserDto() {
    }

    public AdminUserDto(Long id, String username, String email, String fullName, boolean enabled, boolean accountNonLocked, boolean emailVerified, String roles, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.enabled = enabled;
        this.accountNonLocked = accountNonLocked;
        this.emailVerified = emailVerified;
        this.roles = roles;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public boolean isAccountNonLocked() { return accountNonLocked; }
    public void setAccountNonLocked(boolean accountNonLocked) { this.accountNonLocked = accountNonLocked; }

    public boolean isEmailVerified() { return emailVerified; }
    public void setEmailVerified(boolean emailVerified) { this.emailVerified = emailVerified; }

    public String getRoles() { return roles; }
    public void setRoles(String roles) { this.roles = roles; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static AdminUserDtoBuilder builder() {
        return new AdminUserDtoBuilder();
    }

    public static class AdminUserDtoBuilder {
        private Long id;
        private String username;
        private String email;
        private String fullName;
        private boolean enabled;
        private boolean accountNonLocked;
        private boolean emailVerified;
        private String roles;
        private LocalDateTime createdAt;

        public AdminUserDtoBuilder id(Long id) { this.id = id; return this; }
        public AdminUserDtoBuilder username(String username) { this.username = username; return this; }
        public AdminUserDtoBuilder email(String email) { this.email = email; return this; }
        public AdminUserDtoBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public AdminUserDtoBuilder enabled(boolean enabled) { this.enabled = enabled; return this; }
        public AdminUserDtoBuilder accountNonLocked(boolean accountNonLocked) { this.accountNonLocked = accountNonLocked; return this; }
        public AdminUserDtoBuilder emailVerified(boolean emailVerified) { this.emailVerified = emailVerified; return this; }
        public AdminUserDtoBuilder roles(String roles) { this.roles = roles; return this; }
        public AdminUserDtoBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public AdminUserDto build() {
            return new AdminUserDto(id, username, email, fullName, enabled, accountNonLocked, emailVerified, roles, createdAt);
        }
    }
}
