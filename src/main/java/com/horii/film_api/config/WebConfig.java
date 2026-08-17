package com.horii.film_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // sadece API yollarına uygulanır, Swagger'a dokunmaz
                .allowedOrigins("http://localhost:5173") // Vite dev sunucusunun adresi. Prod'a çıkarsan gerçek alan adını eklersin.
                .allowedMethods("GET", "POST", "DELETE"); //hangi HTTP metotlarına izin. Varsayılan sadece GET, HEAD, POST, DELETE'i açıkça yazmalısın, yoksa favori silme çalışmaz.
    }
}
