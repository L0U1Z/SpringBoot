# Projeto Produtos - atividade MVC
nome: Luiz Guilherme 

nome: Alex Dias

## O que foi acrescentado
- Cliente: id, nome, email e telefone.
- Fornecedor: id, nome, empresa, cnpj e telefone.
- Funcionarios: id, nome, cargo, email e salario.
- Cada classe possui Entity (Model), Repository e Controller próprios.
- Cada Controller disponibiliza GET, GET por id, POST, PUT e DELETE.

## Endpoints
Todos usam o endereço base `http://localhost:8080`.

| Recurso | Listar | Buscar por ID | Cadastrar | Atualizar | Excluir |
|---|---|---|---|---|---|
| Cliente | GET /api/cliente | GET /api/cliente/{id} | POST /api/cliente | PUT /api/cliente/{id} | DELETE /api/cliente/{id} |
| Fornecedor | GET /api/fornecedor | GET /api/fornecedor/{id} | POST /api/fornecedor | PUT /api/fornecedor/{id} | DELETE /api/fornecedor/{id} |
| Funcionarios | GET /api/funcionarios | GET /api/funcionarios/{id} | POST /api/funcionarios | PUT /api/funcionarios/{id} | DELETE /api/funcionarios/{id} |

Os endpoints originais de Produto foram mantidos em `/api/produto`.

## Banco de dados
O arquivo `application.properties` está configurado para MySQL local, banco `produtos`, usuário `root` e senha vazia, conforme o projeto recebido. Ajuste usuário e senha se forem diferentes na sua instalação. Com `spring.jpa.hibernate.ddl-auto=update`, o JPA cria/atualiza as tabelas das entidades ao iniciar a aplicação.

O driver JDBC foi atualizado para `com.mysql.cj.jdbc.Driver`, nome utilizado pelo MySQL Connector/J atual.

## Exemplos de JSON

### POST /api/cliente
```json
{
  "nome": "Ana Souza",
  "email": "ana@email.com",
  "telefone": "11999990000"
}
```

### POST /api/fornecedor
```json
{
  "nome": "Carlos Lima",
  "empresa": "Distribuidora Central",
  "cnpj": "12345678000199",
  "telefone": "1133334444"
}
```

### POST /api/funcionarios
```json
{
  "nome": "Mariana Alves",
  "cargo": "Assistente",
  "email": "mariana@email.com",
  "salario": 2500.0
}
```

Para PUT, envie os mesmos campos do POST no endereço com o ID. O campo `id` é gerado automaticamente pelo banco.

## Como executar
1. Abra a pasta `StringBoot` na IDE.
2. Confira se o MySQL está iniciado e se as credenciais em `src/main/resources/application.properties` estão corretas.
3. Execute `ApiApplication.java` ou rode `mvn spring-boot:run` no terminal dentro da pasta `StringBoot`.
4. Teste os endpoints com Postman, Insomnia ou Thunder Client.
