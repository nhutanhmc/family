package com.family.moments.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "Media")
@Data
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "MediaID")
    private UUID id;

    // --- QUAN HỆ KHÓA NGOẠI (Foreign Key) ---
    // Tư duy: "Bức ảnh này thuộc về User nào?"
    @ManyToOne // Mối quan hệ Nhiều-Một
    @JoinColumn(name = "UploaderID", nullable = false) // Tên cột khóa ngoại trong SQL
    private User uploader; // Trong Java, ta lưu cả Object User, không lưu mỗi ID
    // ----------------------------------------

    // Quan hệ: Nhiều Media thuộc về 1 Album
    @ManyToOne
    @JoinColumn(name = "AlbumID") // Tên cột khóa ngoại trong SQL
    @lombok.ToString.Exclude //Khi bạn dùng @Data (Lombok) cho cả 2 Class có quan hệ cha-con (Album <-> Media)
                            // , hàm toString() của Lombok sẽ bị lỗi đệ quy vô tận (Album gọi Media,
                            //Media gọi ngược lại Album
    private Album album; // Biến này tên là "album", khớp với mappedBy bên kia
    // ---------------------


    @Column(name = "FileName", nullable = false)
    private String fileName;

    // --- THAY ĐỔI Ở ĐÂY ---
    // Cũ: private String filePath;
    // Mới: Lưu URL và PublicID
    @Column(name = "Url", nullable = false, length = 1000)
    private String url; // Link ảnh (để hiển thị lên web)

    @Column(name = "CloudinaryPublicId")
    private String cloudinaryPublicId; // ID định danh (để xóa/sửa ảnh)
    // ----------------------

    @Column(name = "FileType", length = 20)
    private String fileType; // "IMAGE", "VIDEO"

    @Column(name = "TakenAt")
    private LocalDateTime takenAt;

    @Column(name = "IsPrivate")
    private Boolean isPrivate = false;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}