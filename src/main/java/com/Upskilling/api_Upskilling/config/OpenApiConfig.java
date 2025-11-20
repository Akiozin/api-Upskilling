package com.Upskilling.api_Upskilling.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Upskilling/Reskilling 2030")
                        .version("1.0")
                        .description("API para a Global Solution (FIAP) sobre o Futuro do Trabalho. " +
                                "Permite o gerenciamento de usuários e trilhas de aprendizagem.")
                        .termsOfService("http://swagger.io/terms/")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}