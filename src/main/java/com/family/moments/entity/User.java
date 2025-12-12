package com.family.moments.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID; // <--- 1. Import thư viện UUID

@Entity
@Table(name = "Users")
@Data
public class User {

    // --- KHU VỰC THAY ĐỔI QUAN TRỌNG ---
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // 2. Yêu cầu sinh mã UUID ngẫu nhiên
    @Column(name = "UserID")
    private UUID id; // 3. Đổi kiểu dữ liệu từ Integer sang UUID
    // ------------------------------------

    @Column(name = "Username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "PasswordHash", nullable = false)
    private String password;

    @Column(name = "FullName", nullable = false, length = 100)
    private String fullName;

    @Column(name = "Email", length = 100)
    private String email;

    @Column(name = "Role", length = 20)
    private String role;

    @Column(name = "AvatarUrl", length = 500)
    private String avatarUrl;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}