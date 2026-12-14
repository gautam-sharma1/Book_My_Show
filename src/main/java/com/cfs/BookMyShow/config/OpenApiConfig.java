package com.cfs.BookMyShow.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfig {

    
    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI bookMyShowOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("BookMyShow API")
                        .version("1.0")
                        .description("""
                                Movie ticket booking REST API built with Spring Boot, Spring Security (JWT),
                                Spring Data JPA and MySQL.

                                HOW TO USE THIS PAGE
                                1. POST /api/auth/login with admin@bms.com / admin123
                                2. copy the token from the response
                                3. click the Authorize button (top right) and paste it
                                4. you can now call the protected endpoints

                                ROLES
                                - public : browsing movies, shows, cities, theaters, screens, seats
                                - USER   : booking seats, viewing and cancelling your own bookings
                                - ADMIN  : creating/updating/deleting the catalogue, managing users
                                """)
                        .contact(new Contact().name("Gautam Sharma")))


                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))

                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SECURITY_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)   
                                        .scheme("bearer")                 
                                        .bearerFormat("JWT")              
                                        .description("Paste the token returned by POST /api/auth/login")));
    }
}
