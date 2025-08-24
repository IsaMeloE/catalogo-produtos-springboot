package com.desafio.product_service;

import com.desafio.product_service.catalogo.Produto;
import com.desafio.product_service.catalogo.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class ProdutoRepositoryTest {

    @Autowired
    ProdutoRepository repositorio;

    @Test
    void deveSalvarEBuscarProduto() {
        var p = new Produto(null, "Mouse", "Óptico", new BigDecimal("49.90"));
        var salvo = repositorio.save(p);

        var buscado = repositorio.findById(salvo.getId());
        assertThat(buscado).isPresent();
        assertThat(buscado.get().getNome()).isEqualTo("Mouse");
    }
}
