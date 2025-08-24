package com.desafio.product_service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)

public class ProdutoApiTest {

    @Autowired
    TestRestTemplate http;

    @Test
    void deveCriarEListarProduto() {
        var body = Map.of(
                "nome", "Teclado",
                "descricao", "Mecânico",
                "preco", new BigDecimal("299.00")
        );
        var createResp = http.postForEntity("/produtos", body, Map.class);
        assertThat(createResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(createResp.getBody()).containsEntry("nome", "Teclado");

        var listResp = http.getForEntity("/produtos", Object[].class);
        assertThat(listResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listResp.getBody()).isNotEmpty();
    }

    @Test
    void deveValidarNomeObrigatorio() {
        Map<String,Object> body = Map.of(
                "descricao","Sem nome",
                "preco", new BigDecimal("10.00")
        );
        var resp = http.postForEntity("/produtos", body, Map.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deveValidarPrecoPositivo() {
        Map<String,Object> body = Map.of(
                "nome","Coisa",
                "descricao","Inválida",
                "preco", new BigDecimal("-1.00")
        );
        var resp = http.postForEntity("/produtos", body, Map.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deveRetornar404AoBuscarInexistente() {
        var resp = http.getForEntity("/produtos/999999", Map.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void deveCriarEBuscarPorId() {
        Map<String,Object> create = Map.of(
                "nome","Headset",
                "descricao","USB",
                "preco", new BigDecimal("199.90")
        );
        var created = http.postForEntity("/produtos", create, Map.class);
        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long id = ((Number)created.getBody().get("id")).longValue();

        var byId = http.getForEntity("/produtos/" + id, Map.class);
        assertThat(byId.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(byId.getBody()).containsEntry("nome","Headset");
    }

    @Test
    void deveAtualizarSemAlterarQuantidade() {
        Map<String,Object> p = Map.of("nome","Teclado","descricao","Mecânico","preco",new BigDecimal("300.00"));
        var created = http.postForEntity("/produtos", p, Map.class);
        Long id = ((Number)created.getBody().get("id")).longValue();

        var before = http.exchange("/produtos", HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String,Object>>>() {});
        int countBefore = before.getBody().size();

        Map<String,Object> upd = Map.of("nome","Teclado Pro","descricao","ABNT2","preco",new BigDecimal("350.00"));
        var putResp = http.exchange("/produtos/"+id, HttpMethod.PUT,
                new HttpEntity<>(upd, new HttpHeaders(){{
                    setContentType(MediaType.APPLICATION_JSON);
                }}), new ParameterizedTypeReference<Map<String,Object>>(){});
        assertThat(putResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(putResp.getBody()).containsEntry("nome","Teclado Pro");

        var after = http.exchange("/produtos", HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String,Object>>>() {});
        assertThat(after.getBody().size()).isEqualTo(countBefore);
    }

    @Test
    void deveDeletarEEntaoRetornar404() {
        Map<String,Object> p = Map.of("nome","Mouse","descricao","Óptico","preco",new BigDecimal("49.90"));
        var created = http.postForEntity("/produtos", p, Map.class);
        Long id = ((Number)created.getBody().get("id")).longValue();

        http.delete("/produtos/"+id);

        var byId = http.getForEntity("/produtos/"+id, Map.class);
        assertThat(byId.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void deletarInexistente_deveSerIdempotenteOu404() {
        var deleteResp = http.exchange("/produtos/999999", HttpMethod.DELETE, null, Void.class);
        assertThat(deleteResp.getStatusCode()).isIn(HttpStatus.NO_CONTENT, HttpStatus.NOT_FOUND);
    }
}
