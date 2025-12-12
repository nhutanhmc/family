package com.family.moments.service;

import com.family.moments.dto.request.CommentRequest;
import com.family.moments.dto.response.CommentResponse;
import com.family.moments.entity.Comment;
import com.family.moments.entity.Media;
import com.family.moments.entity.User;
import com.family.moments.repository.CommentRepository;
import com.family.moments.repository.MediaRepository;
import com.family.moments.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final MediaRepository mediaRepository;
    private final UserRepository userRepository;

    // --- HÀM THÊM COMMENT (Đã sửa kiểu trả về thành DTO) ---
    public CommentResponse addComment(CommentRequest request) {
        // 1. Lấy User từ Token
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        // 2. Lấy Ảnh cần comment
        Media media = mediaRepository.findById(request.getMediaId())
                .orElseThrow(() -> new RuntimeException("Ảnh không tồn tại"));

        // 3. Tạo Entity
        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setUser(currentUser);
        comment.setMedia(media);

        // 4. Set tọa độ (nếu có)
        comment.setTimestamp(request.getTimestamp());
        comment.setCoordinateX(request.getCoordinateX());
        comment.setCoordinateY(request.getCoordinateY());

        // 5. Logic phân cấp (Chặn cấp 3)
        if (request.getParentCommentId() != null) {
            Comment parent = commentRepository.findById(request.getParentCommentId())
                    .orElseThrow(() -> new RuntimeException("Comment cha không tồn tại"));

            if (parent.getParentComment() != null) {
                throw new RuntimeException("Chỉ hỗ trợ 2 cấp bình luận!");
            }
            comment.setParentComment(parent);
        }

        // 6. Lưu xuống DB
        Comment savedComment = commentRepository.save(comment);

        // --- BƯỚC QUAN TRỌNG NHẤT: CHUYỂN ENTITY SANG DTO ---
        // Để tránh lỗi JSON dài 20.000 dòng
        return mapToDTO(savedComment);
    }

    // --- HÀM LẤY DANH SÁCH (Giữ nguyên) ---
    public List<CommentResponse> getCommentsByMedia(UUID mediaId) {
        List<Comment> allComments = commentRepository.findByMedia_IdOrderByCreatedAtAsc(mediaId);
        List<CommentResponse> rootComments = new ArrayList<>();

        for (Comment comment : allComments) {
            if (comment.getParentComment() == null) {
                rootComments.add(mapToDTO(comment));
            }
        }
        return rootComments;
    }

    // --- HÀM CHUYỂN ĐỔI (MAPPER) ---
    private CommentResponse mapToDTO(Comment comment) {
        List<CommentResponse> replyDTOs = new ArrayList<>();

        if (comment.getReplies() != null) {
            for (Comment reply : comment.getReplies()) {
                replyDTOs.add(mapToDTO(reply));
            }
        }

        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .username(comment.getUser().getUsername()) // Lấy tên user
                .avatarUrl(comment.getUser().getAvatarUrl())
                .coordinateX(comment.getCoordinateX())
                .coordinateY(comment.getCoordinateY())
                .timestamp(comment.getTimestamp())
                .createdAt(comment.getCreatedAt())
                .replies(replyDTOs) // Danh sách con (nếu có)
                .build();
    }
}