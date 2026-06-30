package com.rajan.bookstore.config;

import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.tags.Tag; // Added this
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                //  Project Information
                .info(new Info()
                        .title("\uD83D\uDCDA Bookstore Management System API")
                        .version("1.0")
                        .description("RESTful API for an online bookstore. " +
                                "Note: Protected operations return 401 to trigger the Registration Panel.")
                        .contact(new Contact()
                                .name("Rajan Gupta")
                                .email("rajangupta99209119@gmail.com")
                                .url("https://www.linkedin.com/in/rajan-gupta-64a932287/"))
                )
                //  Server Configuration
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Local Development Server")
                ))
                //  Defined Tags (Organizes UI Sections)
//                .tags(List.of(
//                        new Tag().name("Authentication & Security").description("Endpoints for user registration and JWT login"),
//                        new Tag().name("Book Management").description("Admin and Public operations for browsing and updating books"),
//                        new Tag().name("Customer Reviews").description("Operations for handling ratings and reviews"),
//                        new Tag().name("Order Operations").description("Lifecycle management of client purchases")
//                ))
                //  JWT Security
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Enter your JWT token in the format: Bearer <your_token>")));
    }
}