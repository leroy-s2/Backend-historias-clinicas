package com.leroy.sistemas.examenbackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión de Historias Clínicas")
                        .description("API REST para la gestión de pacientes, médicos e historias clínicas")
                        .version("1.0.0"));
    }
}
