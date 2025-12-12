package com.family.moments.service;

import com.family.moments.dto.request.LoginRequest;
import com.family.moments.dto.response.LoginResponse; // Nhớ import cái này
import com.family.moments.entity.User;
import com.family.moments.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService; // <--- 1. Gọi máy in vé vào

    // Đổi kiểu trả về từ String sang LoginResponse
    public LoginResponse login(LoginRequest request) {

        // A. Xác thực (Như cũ)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // B. Nếu xác thực thành công -> Tìm User để lấy thông tin
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // C. Sinh Token (In vé)
        String token = jwtService.generateToken(user.getUsername());

        // D. Trả về JSON đẹp đẽ
        return LoginResponse.builder()
                .accessToken(token)
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }
}