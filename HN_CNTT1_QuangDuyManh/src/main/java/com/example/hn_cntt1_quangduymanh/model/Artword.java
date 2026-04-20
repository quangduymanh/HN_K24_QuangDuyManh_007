package com.example.hn_cntt1_quangduymanh.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;

public class Artword {

    private Long id;

    @NotBlank(message = "Vui lòng nhập tên tác phẩm")
    @Size(min = 5, max = 150, message = "Tên tác phẩm phải từ 5 đến 150 ký tự")
    private String title;

    @NotBlank(message = "Vui lòng nhập tác giả")
    @Size(min = 1, max = 100, message = "Tên tác giả không được để trống")
    @Pattern(regexp = "\\S+", message = "Tên tác giả không được chứa khoảng trắng")
    private String artist;

    @NotNull(message = "Vui lòng nhập Năm sáng tác")
    @Min(value = 1000, message = "Năm phải lớn hơn hoặc bằng 1000")
    private Integer year;

    private String artImage;

    private MultipartFile imageFile;

    public Artword() {
    }

    public Artword(Long id, String title, String artist, Integer year, String artImage) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.artImage = artImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String productName) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getArtImage() {
        return artImage;
    }

    public void setArtImage(String artImage) {
        this.artImage = artImage;
    }

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }

    public String getImageUrl() {
        if (!StringUtils.hasText(artImage)) {
            return "/images/default-gadget.svg";
        }
        return "/uploads/" + UriUtils.encodePathSegment(artImage, StandardCharsets.UTF_8);
    }
}

