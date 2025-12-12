package com.family.moments.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Albums")
@Data
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "AlbumID")
    private UUID id;

    @Column(name = "Title", nullable = false)
    private String title;

    @Column(name = "Description")
    private String description;

    @Column(name = "EventDate")
    private LocalDateTime eventDate; // Ngày diễn ra sự kiện (VD: Sinh nhật)

    // Quan hệ: 1 Album thuộc về 1 User tạo ra nó
    @ManyToOne
    @JoinColumn(name = "CreatedBy", nullable = false)
    private User createdBy;

    // Quan hệ: 1 Album chứa Nhiều Media
    // mappedBy = "album": Nghĩa là bên Class Media sẽ có một biến tên là "album" quản lý việc này
    // cascade = CascadeType.ALL: Nếu xóa Album, xóa luôn tất cả ảnh trong đó (Tùy chọn)
    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Media> mediaList;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}