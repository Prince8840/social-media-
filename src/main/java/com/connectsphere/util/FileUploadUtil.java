package com.connectsphere.util;

import com.connectsphere.exception.BadRequestException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class FileUploadUtil {

    private FileUploadUtil() {
    }

    public static String saveFile(String uploadDir, MultipartFile multipartFile) throws IOException {
        if (multipartFile == null || multipartFile.isEmpty()) {
            return null;
        }

        String originalFilename = multipartFile.getOriginalFilename();
        String fileExtension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        String cleanExtension = fileExtension.toLowerCase();
        if (!cleanExtension.equals(".jpg") && !cleanExtension.equals(".jpeg") && 
            !cleanExtension.equals(".png") && !cleanExtension.equals(".gif") && !cleanExtension.equals(".webp")) {
            throw new BadRequestException("Only image files (.jpg, .jpeg, .png, .gif, .webp) are allowed");
        }

        String fileName = UUID.randomUUID().toString() + cleanExtension;
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        try (InputStream inputStream = multipartFile.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            return "/uploads/" + fileName;
        } catch (IOException e) {
            throw new IOException("Could not save uploaded file: " + fileName, e);
        }
    }
}
