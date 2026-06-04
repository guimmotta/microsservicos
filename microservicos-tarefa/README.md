# Microsserviços - Cliente e Produto

Projeto com dois microsserviços independentes usando Spring Boot, Spring Web, Spring Data JPA, PostgreSQL, Validation, Lombok e testes.

## Serviços

| Serviço | Porta | Banco | URL Base |
|---|---:|---|---|
| cliente-service | 8081 | cliente_db | http://localhost:8081/clientes |
| produto-service | 8082 | produto_db | http://localhost:8082/produtos |

## Como rodar os bancos

Na pasta raiz do projeto:

```bash
docker compose up -d
```

Isso sobe dois bancos PostgreSQL:

- Cliente DB: localhost:5433
- Produto DB: localhost:5434

Usuário e senha dos dois bancos:

```txt
postgres / postgres
```

## Rodando os serviços

Em terminais separados:

```bash
cd cliente-service
mvn spring-boot:run
```

```bash
cd produto-service
mvn spring-boot:run
```

## Rodando os testes

```bash
cd cliente-service
mvn test
```

```bash
cd produto-service
mvn test
```

## Endpoints de Cliente

```txt
GET    /clientes
GET    /clientes/{id}
POST   /clientes
PUT    /clientes/{id}
DELETE /clientes/{id}
```

Exemplo POST/PUT:

```json
{
  "nome": "Aguinaldo Motta",
  "email": "aguinaldo@email.com",
  "cpf": "12345678900"
}
```

## Endpoints de Produto

```txt
GET    /produtos
GET    /produtos/{id}
POST   /produtos
PUT    /produtos/{id}
DELETE /produtos/{id}
```

Exemplo POST/PUT:

```json
{
  "nome": "Teclado Mecânico",
  "descricao": "Teclado gamer ABNT2",
  "preco": 199.90,
  "estoque": 15
}
```

## Observação

Cada microsserviço possui sua própria porta, seu próprio banco de dados, sua própria entidade, repository, service e controller.
