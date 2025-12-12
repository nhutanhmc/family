package com.family.moments.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class CommentRequest {
    @NotNull(message = "Phải chọn ảnh để bình luận")
    private UUID mediaId; // ID của bức ảnh muốn comment

    @NotBlank(message = "Nội dung không được để trống")
    private String content;

    // --- Các thông số tùy chọn (Có thể null) ---
    // Nếu là video thì gửi cái này
    private Integer timestamp;

    // Nếu là ảnh thì gửi 2 cái này (Số thực từ 0.0 - 1.0)
    private Double coordinateX;
    private Double coordinateY;
    private UUID parentCommentId;
}