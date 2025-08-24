package com.desafio.product_service;

import com.desafio.product_service.catalogo.Produto;
import com.desafio.product_service.catalogo.ProdutoRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

    @Bean
    CommandLineRunner carregarDados(ProdutoRepository repositorio) {
        return args -> {
            if (repositorio.count() == 0) {
                repositorio.saveAll(List.of(
                        new Produto(null, "Mouse", "Mouse optico USB", new BigDecimal("49.90")),
                        new Produto(null, "Teclado", "Teclado mecanico ABNT2", new BigDecimal("299.00"))
                ));
            }
        };
    }
}
