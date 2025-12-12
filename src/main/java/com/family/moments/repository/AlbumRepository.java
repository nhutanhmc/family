package com.family.moments.repository;

import com.family.moments.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, UUID> {
    // Tìm album do một user tạo ra
    List<Album> findByCreatedBy_Id(UUID userId);
}