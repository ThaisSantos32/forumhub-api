# ForumHub API

API RESTful para gerenciamento de tópicos em fóruns com autenticação JWT, desenvolvida como solução para o desafio técnico da Alura.

## Tecnologias
- Java 17
- Spring Boot 3.x
- Spring Security
- JWT (JSON Web Tokens)
- H2 Database (dev)
- Flyway (migrations)

## Endpoints

| Método | Rota        | Descrição               | Autenticação |
|--------|-------------|-------------------------|--------------|
| POST   | /login      | Gera token JWT          | Não          |
| POST   | /topicos    | Cria novo tópico        | Sim          |
| GET    | /topicos    | Lista tópicos           | Sim          |
| GET    | /topicos/{id} | Detalha tópico        | Sim          |
| PUT    | /topicos/{id} | Atualiza tópico       | Sim          |
| DELETE | /topicos/{id} | Remove tópico        | Sim          |
