package com.family.moments.service;

import com.family.moments.entity.Media;
import com.family.moments.entity.User;
import com.family.moments.repository.MediaRepository;
import com.family.moments.repository.UserRepository;
import com.family.moments.repository.specification.MediaSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaRepository mediaRepository;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService; // Gọi thằng em chuyên upload

    public Media uploadMedia(MultipartFile file) {
        // 1. Xác định "Ai là người đang upload?" (Lấy từ Token)
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User uploader = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        // 2. Upload file lên Cloudinary
        Map<String, String> result = cloudinaryService.uploadImage(file);

        // 3. Tạo bản ghi Media để lưu vào SQL Server
        Media media = new Media();
        media.setFileName(file.getOriginalFilename()); // Tên file gốc (vd: anh_cuoi.jpg)
        media.setUrl(result.get("url"));               // Link ảnh trên mạng
        media.setCloudinaryPublicId(result.get("publicId")); // ID để xóa sau này
        media.setFileType("IMAGE");                    // Tạm thời set cứng là IMAGE
        media.setUploader(uploader);                   // Gán chủ sở hữu (Quan trọng!)

        // 4. Lưu xuống DB
        return mediaRepository.save(media);
    }

    public java.util.List<Media> getMyMedia() {
        // 1. Lấy username từ Token
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        // 2. Tìm User trong DB để lấy ID
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        // 3. Gọi Thủ kho Media: "Lấy hết ảnh của thằng User có ID này cho tôi"
        // (Hàm này bạn đã khai báo trong MediaRepository lúc trước rồi nhé)
        return mediaRepository.findByUploader_Id(currentUser.getId());
    }

    // Hàm xóa ảnh (theo ID của ảnh)
    public void deleteMedia(UUID mediaId) {
        // 1. Tìm ảnh trong DB xem có tồn tại không
        Media media = mediaRepository.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Ảnh không tồn tại!"));

        // 2. Kiểm tra xem người đang xóa có phải là chủ sở hữu không?
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!media.getUploader().getUsername().equals(currentUsername)) {
            throw new RuntimeException("Bạn không có quyền xóa ảnh này!");
        }

        // 3. Xóa ảnh trên Cloudinary trước (Dùng cái ID mình đã lưu lúc upload)
        cloudinaryService.deleteImage(media.getCloudinaryPublicId());

        // 4. Xóa dữ liệu trong SQL Server sau
        mediaRepository.delete(media);
    }

    public List<Media> searchMedia(String username, LocalDate start, LocalDate end, String type) {
        Specification<Media> spec = Specification.where(null);

        if(username != null ){
            spec= spec.and(MediaSpecifications.hasUploaderName(username));
        }

        if (type != null) {
            spec=spec.and(MediaSpecifications.hasFileType(type));
        }

        if (start != null || end != null) {
            spec = spec.and(MediaSpecifications.createdBetween(start, end));
        }
        return mediaRepository.findAll(spec);
    }
}