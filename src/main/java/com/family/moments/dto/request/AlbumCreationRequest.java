package com.family.moments.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AlbumCreationRequest {
    @NotBlank(message = "Tên album không được để trống")
    private String title;

    private String description;

    // Frontend sẽ gửi chuỗi dạng "2024-12-25T10:00:00"
    private LocalDateTime eventDate;
}