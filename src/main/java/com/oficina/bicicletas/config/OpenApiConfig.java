package com.oficina.bicicletas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracao do Swagger / OpenAPI.
 * Define o titulo e a descricao que aparecem na pagina /swagger-ui.html.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI oficinaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API - Oficina de Manutencao de Bicicletas")
                        .description("Backend REST para gestao de clientes, bicicletas, "
                                + "servicos e ordens de servico de uma oficina de bicicletas.")
                        .version("1.0.0")
                        .contact(new Contact().name("Wilson")));
    }
}
