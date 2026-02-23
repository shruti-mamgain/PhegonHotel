package com.phegondev.PhegonHotel.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull; // <--- Vital import for the warning
import org.springframework.web.servlet.config.annotation.CorsRegistry; // <--- Vital import for the error
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@NonNull CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedOrigins("*");
            }
        };
    }
}

// CORS = Cross-Origin Resource Sharing
// A security feature that controls which domains can access your backend API.
// Frontend (localhost:3000) → Backend (localhost:8080)
// ❌ BLOCKED by browser! , Browser blocks requests from different origins
// (different domain/port) for security.
// /** = Apply to ALL endpoints , Example: /api/rooms, /api/users, /api/bookings
