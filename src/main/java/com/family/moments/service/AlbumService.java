package com.family.moments.service;

import com.family.moments.dto.request.AlbumCreationRequest;
import com.family.moments.entity.Album;
import com.family.moments.entity.Media;
import com.family.moments.entity.User;
import com.family.moments.repository.AlbumRepository;
import com.family.moments.repository.MediaRepository;
import com.family.moments.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final UserRepository userRepository;
    private final MediaRepository mediaRepository;

    public Album createAlbum(AlbumCreationRequest request) {
        // 1. Lấy người dùng đang đăng nhập
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        // 2. Tạo Album mới
        Album album = new Album();
        album.setTitle(request.getTitle());
        album.setDescription(request.getDescription());
        album.setEventDate(request.getEventDate());
        album.setCreatedBy(currentUser); // Gán chủ sở hữu

        // 3. Lưu vào DB
        return albumRepository.save(album);
    }
    public void addMediaToAlbum(UUID albumId, UUID mediaId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        // A. Tìm Album
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album không tồn tại"));

        // B. Tìm Ảnh
        Media media = mediaRepository.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Ảnh không tồn tại"));

        // C. Kiểm tra quyền chủ sở hữu (Chắc chắn cái này là của mình)
        if (!album.getCreatedBy().getUsername().equals(username) ||
                !media.getUploader().getUsername().equals(username)) {
            throw new RuntimeException("Bạn không có quyền thao tác trên dữ liệu này");
        }

        // D. Liên kết: Gán Album cho Media
        media.setAlbum(album);

        // E. Lưu thay đổi
        mediaRepository.save(media);
    }

    public com.family.moments.dto.response.AlbumResponse getAlbumDetail(UUID albumId) {
        // 1. Tìm Album
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album không tồn tại"));

        // 2. Lọc lấy danh sách link ảnh từ danh sách Media
        List<String> urls = album.getMediaList().stream()
                .map(media -> media.getUrl()) // Chỉ lấy cột URL
                .collect(java.util.stream.Collectors.toList());

        // 3. Đóng gói trả về
        return com.family.moments.dto.response.AlbumResponse.builder()
                .id(album.getId())
                .title(album.getTitle())
                .description(album.getDescription())
                .eventDate(album.getEventDate())
                .imageUrls(urls) // Danh sách link ảnh
                .build();
    }

}