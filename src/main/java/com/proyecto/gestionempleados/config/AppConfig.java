package com.proyecto.gestionempleados.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer{
    
    @Override
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/api/**") // Aplica esta configuración a todos los endpoints que empiecen por /api/
            .allowedOrigins("http://localhost:3000") //Solo acepta peticiones de React en local. En producción aquí iría la URL real del frontend
            .allowedMethods("GET", "POST", "PUT", "DELETE") //Los métodos HTTP permitidos desde el frontend
            .allowedHeaders("*"); // Acepta cualquier cabecera HTTP
    }
}
