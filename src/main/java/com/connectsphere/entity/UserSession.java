package com.connectsphere.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_sessions")
public class UserSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false, unique = true, length = 100)
    private String sessionId;

    @Column(nullable = false, length = 50)
    private String username;

    @Column(name = "login_time", nullable = false)
    private LocalDateTime loginTime;

    @Column(name = "last_access_time", nullable = false)
    private LocalDateTime lastAccessTime;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    public UserSession() {
    }

    public UserSession(Long id, String sessionId, String username, LocalDateTime loginTime, LocalDateTime lastAccessTime, String ipAddress) {
        this.id = id;
        this.sessionId = sessionId;
        this.username = username;
        this.loginTime = loginTime;
        this.lastAccessTime = lastAccessTime;
        this.ipAddress = ipAddress;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDateTime getLoginTime() { return loginTime; }
    public void setLoginTime(LocalDateTime loginTime) { this.loginTime = loginTime; }

    public LocalDateTime getLastAccessTime() { return lastAccessTime; }
    public void setLastAccessTime(LocalDateTime lastAccessTime) { this.lastAccessTime = lastAccessTime; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public static UserSessionBuilder builder() {
        return new UserSessionBuilder();
    }

    public static class UserSessionBuilder {
        private Long id;
        private String sessionId;
        private String username;
        private LocalDateTime loginTime;
        private LocalDateTime lastAccessTime;
        private String ipAddress;

        public UserSessionBuilder id(Long id) { this.id = id; return this; }
        public UserSessionBuilder sessionId(String sessionId) { this.sessionId = sessionId; return this; }
        public UserSessionBuilder username(String username) { this.username = username; return this; }
        public UserSessionBuilder loginTime(LocalDateTime loginTime) { this.loginTime = loginTime; return this; }
        public UserSessionBuilder lastAccessTime(LocalDateTime lastAccessTime) { this.lastAccessTime = lastAccessTime; return this; }
        public UserSessionBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }

        public UserSession build() {
            return new UserSession(id, sessionId, username, loginTime, lastAccessTime, ipAddress);
        }
    }
}
