package com.msOperacion.msOperacion.config;

import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de MS-Operacion")
                        .version("1.0.0")
                        .description("API para el registro de operaciones del examen (configurada desde SwaggerConfig.java)."));
    }
}
