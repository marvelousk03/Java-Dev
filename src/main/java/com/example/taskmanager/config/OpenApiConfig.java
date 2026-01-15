package com.example.taskmanager.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Marks this as a Swagger/OpenAPI configuration class
public class OpenApiConfig {

    /**
     * Configures Swagger to support JWT authentication.
     * Adds the "Authorize" button in Swagger UI.
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                // Require JWT authentication globally (for protected endpoints)
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))

                // Define the JWT security scheme
                .components(
                        new Components().addSecuritySchemes(
                                "bearerAuth",
                                new SecurityScheme()
                                        // HTTP authentication type
                                        .type(SecurityScheme.Type.HTTP)

                                        // Use Bearer token authentication
                                        .scheme("bearer")

                                        // Specify JWT format for clarity
                                        .bearerFormat("JWT")
                        )
                );
    }
}
