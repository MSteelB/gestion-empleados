package com.proyecto.gestionempleados.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
            .title("API DE GESTION DE EMPLEADOS")
            .version("1.0.0")
            .description("API Rest para la gestión de empleados de una empresa")
            .contact(new Contact().name("Miguel Acero").email("miguelacerob@gmail.com")));
    }
}
