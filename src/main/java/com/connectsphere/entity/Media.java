package com.connectsphere.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "media")
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_type", nullable = false, length = 100)
    private String fileType;

    @Column(name = "file_url", nullable = false)
    private String fileUrl;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User uploadedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Media() {
    }

    public Media(Long id, String fileName, String fileType, String fileUrl, Long fileSize, User uploadedBy, LocalDateTime createdAt) {
        this.id = id;
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileUrl = fileUrl;
        this.fileSize = fileSize;
        this.uploadedBy = uploadedBy;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public User getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(User uploadedBy) { this.uploadedBy = uploadedBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static MediaBuilder builder() {
        return new MediaBuilder();
    }

    public static class MediaBuilder {
        private Long id;
        private String fileName;
        private String fileType;
        private String fileUrl;
        private Long fileSize;
        private User uploadedBy;
        private LocalDateTime createdAt;

        public MediaBuilder id(Long id) { this.id = id; return this; }
        public MediaBuilder fileName(String fileName) { this.fileName = fileName; return this; }
        public MediaBuilder fileType(String fileType) { this.fileType = fileType; return this; }
        public MediaBuilder fileUrl(String fileUrl) { this.fileUrl = fileUrl; return this; }
        public MediaBuilder fileSize(Long fileSize) { this.fileSize = fileSize; return this; }
        public MediaBuilder uploadedBy(User uploadedBy) { this.uploadedBy = uploadedBy; return this; }
        public MediaBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Media build() {
            return new Media(id, fileName, fileType, fileUrl, fileSize, uploadedBy, createdAt);
        }
    }
}
