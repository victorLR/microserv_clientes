# cliente-service

Microserviço responsável por **cadastrar, alterar e pesquisar clientes**.

## Tecnologias
- Java 23
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Bean Validation

## Porta
- `8081`

## Como rodar
```bash
mvn spring-boot:run
```

## Endpoints
### Cadastrar cliente
```http
POST /clientes
Content-Type: application/json

{
  "nome": "Victor Affonso",
  "cpf": "12345678900",
  "email": "victor@email.com",
  "telefone": "21999999999"
}
```

### Alterar cliente
```http
PUT /clientes/1
Content-Type: application/json

{
  "nome": "Victor Affonso Silva",
  "cpf": "12345678900",
  "email": "victor.silva@email.com",
  "telefone": "21988888888"
}
```

### Pesquisar todos
```http
GET /clientes
```

### Pesquisar por nome
```http
GET /clientes?nome=victor
```

### Pesquisar por CPF
```http
GET /clientes?cpf=12345678900
```

### Buscar por id
```http
GET /clientes/1
```
