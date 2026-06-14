package tech.kaffa.atlantis.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Libera o consumo da API REST pelo frontend Next.js (que roda em outra porta
 * durante o desenvolvimento).
 */
@Configuration
public class ConfiguracaoWeb implements WebMvcConfigurer {

    @Value("${atlantis.frontend.origins:http://localhost:3000}")
    private String[] origensPermitidas;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(origensPermitidas)
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
