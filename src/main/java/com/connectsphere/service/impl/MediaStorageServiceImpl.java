package com.connectsphere.service.impl;

import com.connectsphere.entity.Media;
import com.connectsphere.entity.User;
import com.connectsphere.exception.BadRequestException;
import com.connectsphere.repository.MediaRepository;
import com.connectsphere.service.MediaStorageService;
import com.connectsphere.util.FileUploadUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class MediaStorageServiceImpl implements MediaStorageService {

    private static final Logger log = LoggerFactory.getLogger(MediaStorageServiceImpl.class);

    private final MediaRepository mediaRepository;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    public MediaStorageServiceImpl(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    @Override
    @Transactional
    public String storeFile(MultipartFile file, User user) {
        if (file == null || file.isEmpty()) {
            return null;
        }

        try {
            String fileUrl = FileUploadUtil.saveFile(uploadDir, file);

            Media media = Media.builder()
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .fileUrl(fileUrl)
                    .fileSize(file.getSize())
                    .uploadedBy(user)
                    .build();

            mediaRepository.save(media);
            log.info("Media file saved successfully: {}", fileUrl);
            return fileUrl;
        } catch (IOException e) {
            log.error("Failed to store media file", e);
            throw new BadRequestException("Could not store file. Please try again.");
        }
    }
}
