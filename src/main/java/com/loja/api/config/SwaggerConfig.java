package com.loja.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do Swagger/OpenAPI.
 * Isso gera aquela página bonita para testar os endpoints sem precisar do Postman.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Produtos - Trabalho de Faculdade")
                        .version("1.0")
                        .description("Sistema de CRUD simples para gerenciar produtos de uma loja."));
    }
}
