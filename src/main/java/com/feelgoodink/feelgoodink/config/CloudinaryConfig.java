package com.feelgoodink.feelgoodink.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dlhqajdjy",
                "api_key", "135943936168182",
                "api_secret", "xLHS3tiued7dy-ERPGAAIml7Kzc"));
    }

}
