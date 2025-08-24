# Catálogo de Produtos 📦

Projeto desenvolvido em **Spring Boot** como parte do **Bootcamp NTT Data - Java & IA para Iniciantes** na [DIO](https://www.dio.me/).

O sistema implementa um **catálogo simples de produtos**, permitindo realizar operações básicas de CRUD (criar, listar, atualizar e remover), com persistência em **banco de dados em memória (H2)** e uma suíte de testes automatizados.

---

## 🚀 Tecnologias

- Java 21+
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- JUnit 5 (testes)

---

## 📖 Funcionalidades

- Criar um produto
- Listar todos os produtos
- Buscar produto por **id**
- Atualizar produto existente
- Deletar produto
- Validação de campos (`nome` obrigatório, `preço` positivo)
- Testes automatizados para cenários de sucesso e erro

---

## ▶️ Como executar

### Via Gradle
```bash
./gradlew bootRun
```

### Via Maven
```
./mvnw spring-boot:run
```

O serviço sobe na porta 8100.

---

## 📡 Endpoints principais

Listar produtos
```
GET http://localhost:8100/produtos
```
Buscar por ID
```
GET http://localhost:8100/produtos/{id}
```
Criar produto
```
POST http://localhost:8100/produtos

{
  "nome": "Headset",
  "descricao": "Headset USB",
  "preco": 199.90
}
```

Atualizar produto

```
PUT http://localhost:8100/produtos/{id}
```

Deletar produto

```
DELETE http://localhost:8100/produtos/{id}
```

---

## 🗄️ Console do banco H2

Acesse: http://localhost:8100/h2

JDBC URL: jdbc:h2:mem:produtos

Usuário: sa

Senha: (em branco)

---

## ✅ Testes

O projeto inclui 8 testes de integração cobrindo os principais cenários:

- Criação e listagem de produto
- Validação de nome obrigatório
- Validação de preço positivo
- Buscar produto inexistente (404)
- Criar e buscar por ID
- Atualizar sem alterar a quantidade total
- Deletar e depois garantir 404
- Deletar inexistente (idempotência)

### Rodando os testes

```
./gradlew test
```

ou

```
./mvnw test
```

---

## 📌 Observação

Este projeto foi desenvolvido como exercício prático do Bootcamp NTT Data - Java & IA para Iniciantes na DIO, com foco em praticar:

- Criação de APIs REST com Spring Boot
- Persistência em banco de memória H2
- Escrita de testes automatizados
- Boas práticas de versionamento no GitHub
