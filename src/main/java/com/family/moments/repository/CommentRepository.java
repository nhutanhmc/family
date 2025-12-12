package com.family.moments.repository;

import com.family.moments.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, UUID> {
    // Tìm tất cả comment của một bức ảnh cụ thể
    // Sắp xếp theo thời gian comment (Cũ nhất lên trước)
    List<Comment> findByMedia_IdOrderByCreatedAtAsc(UUID mediaId);
}