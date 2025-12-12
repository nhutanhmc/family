package com.family.moments.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration // Báo cho Spring biết đây là file cấu hình
public class ApplicationConfig {

    @Bean // Đăng ký công cụ PasswordEncoder vào hệ thống
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}