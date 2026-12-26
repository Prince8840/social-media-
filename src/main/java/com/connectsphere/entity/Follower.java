package com.connectsphere.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "followers", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"follower_id", "following_id"})
})
public class Follower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "follower_id", nullable = false)
    private User follower;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "following_id", nullable = false)
    private User following;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Follower() {
    }

    public Follower(Long id, User follower, User following, LocalDateTime createdAt) {
        this.id = id;
        this.follower = follower;
        this.following = following;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getFollower() { return follower; }
    public void setFollower(User follower) { this.follower = follower; }

    public User getFollowing() { return following; }
    public void setFollowing(User following) { this.following = following; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static FollowerBuilder builder() {
        return new FollowerBuilder();
    }

    public static class FollowerBuilder {
        private Long id;
        private User follower;
        private User following;
        private LocalDateTime createdAt;

        public FollowerBuilder id(Long id) { this.id = id; return this; }
        public FollowerBuilder follower(User follower) { this.follower = follower; return this; }
        public FollowerBuilder following(User following) { this.following = following; return this; }
        public FollowerBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Follower build() {
            return new Follower(id, follower, following, createdAt);
        }
    }
}
