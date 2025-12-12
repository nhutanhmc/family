package com.family.moments.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "Comments")
@Data
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "CommentID")
    private UUID id;

    @Column(name = "Content", nullable = false)
    private String content;

    // --- TÍNH NĂNG SOUNDCLOUD ---
    @Column(name = "MediaTimestamp")
    private Integer timestamp; // Dành cho Video (Giây thứ mấy)

    @Column(name = "CoordinateX")
    private Double coordinateX; // Dành cho Ảnh (Trục X - % chiều ngang)

    @Column(name = "CoordinateY")
    private Double coordinateY; // Dành cho Ảnh (Trục Y - % chiều dọc)
    // ----------------------------

    // Quan hệ: Nhiều Comment thuộc về 1 Ảnh
    @ManyToOne
    @JoinColumn(name = "MediaID", nullable = false)
    private Media media;

    // Quan hệ: Nhiều Comment được viết bởi 1 User
    @ManyToOne
    @JoinColumn(name = "UserID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "ParentCommentID") // Cột khóa ngoại trỏ về chính bảng này
    private Comment parentComment;

    // 2. Comment Cha chứa danh sách Comment Con
    // cascade = Remove: Xóa cha thì con đi theo luôn
    @OneToMany(mappedBy = "parentComment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<Comment> replies;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}