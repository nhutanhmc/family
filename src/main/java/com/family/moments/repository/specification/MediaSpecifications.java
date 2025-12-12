package com.family.moments.repository.specification;

import com.family.moments.entity.Media;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class MediaSpecifications {

    // 1. Tìm theo tên người đăng
    public static Specification<Media> hasUploaderName(String username) {
        return (root, query, cb) -> {
            if (username == null || username.isEmpty()) return null;

            // QUAN TRỌNG: Ở đây phải là "uploader" (trùng với tên biến trong Media.java)
            // Sau đó mới .get("username") (tên biến trong User.java)
            return cb.like(root.get("uploader").get("username"), "%" + username + "%");
        };
    }

    // 2. Tìm trong khoảng thời gian
    public static Specification<Media> createdBetween(LocalDate start, LocalDate end) {
        return (root, query, cb) -> {
            if (start == null && end == null) return null;

            // Logic chuyển đổi ngày -> giờ vẫn giữ nguyên
            LocalDateTime startDateTime = (start != null)
                    ? start.atStartOfDay()
                    : LocalDateTime.MIN;

            LocalDateTime endDateTime = (end != null)
                    ? end.atTime(LocalTime.MAX)
                    : LocalDateTime.MAX;

            // "createdAt": Trùng với tên biến trong Media.java
            return cb.between(root.get("createdAt"), startDateTime, endDateTime);
        };
    }

    // 3. Tìm theo loại file (IMAGE/VIDEO)
    public static Specification<Media> hasFileType(String type) {
        return (root, query, cb) -> {
            if (type == null || type.isEmpty()) return null;

            // "fileType": Trùng với tên biến trong Media.java
            return cb.equal(root.get("fileType"), type);
        };
    }
}