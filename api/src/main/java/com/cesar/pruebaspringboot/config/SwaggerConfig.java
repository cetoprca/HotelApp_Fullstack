package com.cesar.pruebaspringboot.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info().title("HotelesAPI")
                        .description("Ejemplo de API REST")
                        .contact(new Contact()
                                .name("Cesar")
                                .email("cetoprca@gmail.com")
                                .url("https://www.github.com/cetoprca"))
                        .version("1.0"));
    }

}