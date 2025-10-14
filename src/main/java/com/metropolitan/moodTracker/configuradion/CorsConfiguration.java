package com.metropolitan.moodTracker.configuradion;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configures Cross-Origin Resource Sharing (CORS) for the application.
 *
 * This configuration allows requests from the frontend application running
 * on http://localhost:5173 to access the API endpoints under /api/**.
 *
 * Allowed HTTP methods: GET, POST, PATCH, PUT, DELETE, OPTIONS
 * Allowed headers: all
 * Preflight cache duration: 3600 seconds (1 hour)
 */

@Configuration
public class CorsConfiguration implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET","POST","PATCH","PUT","DELETE","OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}
