package com.example.hn_cntt1_quangduymanh.service;

import com.example.hn_cntt1_quangduymanh.config.StoragePaths;
import com.example.hn_cntt1_quangduymanh.model.Artword;
import com.example.hn_cntt1_quangduymanh.repository.ArtwordRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

@Service
public class ArtwordService {

    private final ArtwordRepository gadgetRepository;

    public ArtwordService(ArtwordRepository gadgetRepository) {
        this.gadgetRepository = gadgetRepository;
    }

    public List<Artword> findAll() {
        return gadgetRepository.findAll();
    }

    public List<Artword> search(String keyword) {
        return gadgetRepository.search(keyword);
    }

    public Optional<Artword> findById(Long id) {
        return gadgetRepository.findById(id);
    }

    public Artword save(Artword gadget) {
        Artword existing = null;
        if (gadget.getId() != null) {
            existing = gadgetRepository.findById(gadget.getId()).orElse(null);
        }

        MultipartFile imageFile = gadget.getImageFile();
        if (imageFile != null && !imageFile.isEmpty()) {
            String newFileName = storeImage(imageFile);
            if (existing != null && StringUtils.hasText(existing.getArtImage())) {
                deleteStoredImage(existing.getArtImage());
            }
            gadget.setArtImage(newFileName);
        } else if (existing != null && !StringUtils.hasText(gadget.getArtImage())) {
            gadget.setArtImage(existing.getArtImage());
        }

        Artword saved = gadgetRepository.save(gadget);
        saved.setImageFile(null);
        return saved;
    }

    public boolean deleteById(Long id) {
        Optional<Artword> gadget = gadgetRepository.deleteById(id);
        gadget.ifPresent(value -> {
            if (StringUtils.hasText(value.getArtImage())) {
                deleteStoredImage(value.getArtImage());
            }
        });
        return gadget.isPresent();
    }

    public boolean isAllowedImageFile(MultipartFile file) {
        if (file == null || file.isEmpty() || !StringUtils.hasText(file.getOriginalFilename())) {
            return true;
        }
        String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
        if (extension == null) {
            return false;
        }
        String lowerExtension = extension.toLowerCase(Locale.ROOT);
        return "jpg".equals(lowerExtension) || "png".equals(lowerExtension);
    }

    private String storeImage(MultipartFile file) {
        if (!isAllowedImageFile(file)) {
            throw new IllegalArgumentException("Chỉ chấp nhận file .jpg hoặc .png");
        }

        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename() == null ? "" : file.getOriginalFilename());
        String extension = StringUtils.getFilenameExtension(originalFilename);
        if (!StringUtils.hasText(extension)) {
            throw new IllegalArgumentException("File ảnh phải có đuôi .jpg hoặc .png");
        }

        String storedFileName = UUID.randomUUID() + "." + extension.toLowerCase(Locale.ROOT);
        Path uploadDirectory = StoragePaths.ensureUploadDirectory();
        Path targetFile = uploadDirectory.resolve(storedFileName);

        try {
            Files.copy(file.getInputStream(), targetFile, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            throw new IllegalStateException("Không thể lưu file ảnh", exception);
        }

        return storedFileName;
    }

    private void deleteStoredImage(String fileName) {
        try {
            Files.deleteIfExists(StoragePaths.uploadDirectory().resolve(fileName));
        } catch (IOException exception) {
            throw new IllegalStateException("Không thể xóa file ảnh cũ", exception);
        }
    }
}

