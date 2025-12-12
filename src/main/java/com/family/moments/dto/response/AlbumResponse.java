package com.family.moments.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class AlbumResponse {
    private UUID id;
    private String title;
    private String description;
    private LocalDateTime eventDate;

    // Chúng ta chỉ trả về danh sách đường link ảnh (String) cho nhẹ
    private List<String> imageUrls;
}