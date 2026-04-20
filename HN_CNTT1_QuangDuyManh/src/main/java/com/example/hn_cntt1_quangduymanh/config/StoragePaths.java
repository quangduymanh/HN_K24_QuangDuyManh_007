package com.example.hn_cntt1_quangduymanh.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class StoragePaths {

    private static final String UPLOAD_FOLDER_NAME = "hn_cntt1_quangduymanh-uploads";

    private StoragePaths() {
    }

    public static Path uploadDirectory() {
        return Paths.get(System.getProperty("user.home"), UPLOAD_FOLDER_NAME).toAbsolutePath().normalize();
    }

    public static String uploadResourceLocation() {
        String location = uploadDirectory().toUri().toString();
        return location.endsWith("/") ? location : location + "/";
    }

    public static Path ensureUploadDirectory() {
        Path uploadDir = uploadDirectory();
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException exception) {
            throw new IllegalStateException("Không thể tạo thư mục upload ảnh: " + uploadDir, exception);
        }
        return uploadDir;
    }
}

