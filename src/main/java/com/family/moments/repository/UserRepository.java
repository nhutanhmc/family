package com.family.moments.repository;

import com.family.moments.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

// <User, UUID>: Quản lý bảng User, Khóa chính kiểu UUID
public interface UserRepository extends JpaRepository<User, UUID> {

    // Ma thuật 1: Tự động tạo câu lệnh: SELECT * FROM Users WHERE Email = ?
    Optional<User> findByEmail(String email);

    // Ma thuật 2: Tự động tạo câu lệnh: SELECT * FROM Users WHERE Username = ?
    Optional<User> findByUsername(String username);

    // Ma thuật 3: Kiểm tra tồn tại: SELECT COUNT(*) FROM Users WHERE Email = ?
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}