package com.family.moments.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", "ddyhzrir5");
        config.put("api_key", "252455369624395");
        config.put("api_secret", "EBpnkCipGiUVJ7Ixi2eI_V6OG28");
        return new Cloudinary(config);
    }
}