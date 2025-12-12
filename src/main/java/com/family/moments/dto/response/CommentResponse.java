package com.family.moments.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class CommentResponse {
    private UUID id;
    private String content;
    private String username; // Tên người viết
    private String avatarUrl; // Avatar người viết (nếu có)

    // Tọa độ SoundCloud
    private Double coordinateX;
    private Double coordinateY;
    private Integer timestamp;

    private LocalDateTime createdAt;

    // --- DANH SÁCH REPLY (CON) ---
    private List<CommentResponse> replies;
}