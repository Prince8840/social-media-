package com.connectsphere.service;

import com.connectsphere.entity.User;
import org.springframework.web.multipart.MultipartFile;

public interface MediaStorageService {
    String storeFile(MultipartFile file, User user);
}
