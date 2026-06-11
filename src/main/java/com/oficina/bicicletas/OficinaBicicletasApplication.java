package com.oficina.bicicletas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicacao.
 * A anotacao @SpringBootApplication liga toda a "magica" do Spring Boot:
 * configura o servidor web, escaneia os pacotes e sobe a aplicacao.
 */
@SpringBootApplication
public class OficinaBicicletasApplication {

    public static void main(String[] args) {
        SpringApplication.run(OficinaBicicletasApplication.class, args);
    }
}
