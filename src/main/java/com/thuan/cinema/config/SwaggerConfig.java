package com.thuan.cinema.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

/**
 * Swagger/OpenAPI Configuration
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cinema Booking System API")
                        .version("1.0.0")
                        .description("API for Cinema Booking System")
                        .contact(new Contact()
                                .name("Thuan")
                                .email("contact@cinema.local")
                                .url("http://localhost:8080")));
    }
}
