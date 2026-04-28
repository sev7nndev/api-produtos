package com.loja.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal que inicia o Spring Boot.
 * O componente scan vai buscar automaticamente por classes anotadas 
 * nos subpacotes desta classe.
 */
@SpringBootApplication
public class ApiProdutosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiProdutosApplication.class, args);
	}

}
