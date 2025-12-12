package com.family.moments.service;

import com.cloudinary.Cloudinary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {

    // 1. Tiêm Bean Cloudinary (đã cấu hình ở file CloudinaryConfig) vào đây
    private final Cloudinary cloudinary;

    public Map<String, String> uploadImage(MultipartFile file) {
        try {
            // 2. Gọi lệnh Upload của Cloudinary
            // - file.getBytes(): Chuyển file ảnh thành mảng byte (dữ liệu thô) để gửi đi
            // - Map.of(): Tham số cấu hình thêm (để trống vì ta upload mặc định)
            Map data = cloudinary.uploader().upload(file.getBytes(), Map.of());

            // 3. Lấy kết quả trả về
            // Cloudinary trả về một cái Map chứa rất nhiều thông tin (kích thước, định dạng...)
            // Ta chỉ cần lấy 2 cái quan trọng nhất:
            String url = (String) data.get("secure_url"); // Link ảnh (https://...)
            String publicId = (String) data.get("public_id"); // ID ảnh (để sau này xóa)

            // 4. Đóng gói lại trả về cho ai gọi hàm này
            return Map.of(
                    "url", url,
                    "publicId", publicId
            );

        } catch (IOException e) {
            // 5. Xử lý lỗi (Nếu mất mạng, file hỏng...)
            throw new RuntimeException("Lỗi khi upload ảnh lên Cloudinary: " + e.getMessage());
        }
    }

    // Hàm xóa ảnh trên Cloudinary
    public void deleteImage(String publicId) {
        try {
            // Lệnh destroy yêu cầu publicId để biết xóa ảnh nào
            cloudinary.uploader().destroy(publicId, Map.of());
        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi xóa ảnh trên Cloudinary: " + e.getMessage());
        }
    }
}