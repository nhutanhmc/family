package com.family.moments.dto.response;

import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileResponse {
    private UUID id;        // Dùng UUID cho khớp với Entity
    private String username;
    private String email;
    private String fullName; // Sửa full_name -> fullName
    private String role;
}