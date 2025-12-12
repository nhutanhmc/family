package com.family.moments.service;

import com.family.moments.dto.request.UserCreationRequest;
import com.family.moments.dto.response.ProfileResponse;
import com.family.moments.entity.User;
import com.family.moments.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service // 1. Đánh dấu đây là Đầu Bếp (Service) để Spring quản lý
public class UserService {

    @Autowired // 2. Tự động "tiêm" (Inject) Thủ kho vào để dùng
    private UserRepository userRepository;

    @Autowired // <--- THÊM DÒNG NÀY
    private PasswordEncoder passwordEncoder;
    // Hàm đăng ký thành viên mới
    public User createUser(UserCreationRequest request) {

        // Bước 1: Kiểm tra xem username đã tồn tại chưa?
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Lỗi: Tên đăng nhập đã tồn tại!");
        }

        // Bước 2: Chuyển đổi từ "Phiếu gọi món" (DTO) sang "Nguyên liệu" (Entity)
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(encodedPassword);
        newUser.setFullName(request.getFullName());
        newUser.setEmail(request.getEmail());
        newUser.setRole("MEMBER"); // Mặc định là thành viên thường

        // Bước 3: Gọi thủ kho lưu vào Database
        return userRepository.save(newUser);
    }

    public ProfileResponse getMyProfile() {
        // 1. Lấy Username từ "Thẻ bài" (SecurityContext) mà Token đã tạo ra
        // (Lúc đăng nhập thành công, ta đã lưu authentication vào đây)
        var context = SecurityContextHolder.getContext();
        String currentUsername = context.getAuthentication().getName();

        // 2. Dùng username đó tìm User trong Database
        User user = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User not found")); // Lý thuyết thì không bao giờ xảy ra nếu Token đúng

        // 3. Chuyển đổi (Map) từ Entity sang DTO Response
        return ProfileResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .build();
    }
}