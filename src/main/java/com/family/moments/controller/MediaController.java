package com.family.moments.controller;

import com.family.moments.entity.Media;
import com.family.moments.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService; // Gọi nhạc trưởng

    @PostMapping("/upload")
    public Media upload(@RequestParam("file") MultipartFile file) {
        // Upload và Lưu DB, trả về thông tin đầy đủ của Media vừa tạo
        return mediaService.uploadMedia(file);
    }

    @GetMapping
    public java.util.List<Media> getMyMedia() {
        return mediaService.getMyMedia();
    }

    // 3. API Xóa ảnh
    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        mediaService.deleteMedia(id);
        return "Đã xóa ảnh thành công!";
    }

    @GetMapping("/search")
    public List<Media> searchMedia(
            // required = false nghĩa là người dùng có thể không gửi
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) LocalDate start,
            @RequestParam(required = false) LocalDate end
    ) {
        // 1. Gọi Service để xử lý tìm kiếm
        // return mediaService.searchMedia(type, uploaderId, startDate, endDate);
        return null; // (Tạm thời)
    }
}