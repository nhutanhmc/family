package com.family.moments.repository;

import com.family.moments.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;
import java.util.List;

public interface MediaRepository extends JpaRepository<Media, UUID>, JpaSpecificationExecutor<Media> {

    // Tìm tất cả ảnh được đăng bởi một User cụ thể
    // SQL ngầm: SELECT * FROM Media WHERE UploaderID = ?
    List<Media> findByUploader_Id(UUID uploaderId);
}