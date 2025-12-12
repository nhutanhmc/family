package com.family.moments.controller;

import com.family.moments.dto.request.UserCreationRequest;
import com.family.moments.dto.response.ProfileResponse;
import com.family.moments.entity.User;
import com.family.moments.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public User createUser(@Valid @RequestBody UserCreationRequest request) {
        return userService.createUser(request);
    }

    // --- SỬA LẠI HÀM NÀY ---
    @GetMapping("/profile")
    public ProfileResponse getProfile() {
        // Không nhận tham số gì cả, Service tự biết lấy ai dựa vào Token
        return userService.getMyProfile();
    }
}