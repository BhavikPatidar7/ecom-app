package com.ecomapp.ecomapp.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customConfig(){
        return new OpenAPI().info(
                new Info().title("EcomApplication API Endpoints").
                        description("API Endpoints for EcomApplication")).
                        servers(Arrays.asList(
                                new Server().url("http://localhost:8080").description("Dev"),
                                new Server().url("http//prod:8080").description("Production: currently not available")
                        )).addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components().addSecuritySchemes(
                        "bearerAuth", new SecurityScheme().
                                type(SecurityScheme.Type.HTTP).
                                scheme("bearer").
                                bearerFormat("JWT").
                                in(SecurityScheme.In.HEADER).
                                name("Authorization")
                ));
    }
}
