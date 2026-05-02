# Agenda de Contatos API 📱

API REST de Agenda com busca por nome, filtro por grupo e sistema de favoritos.

## 🚀 Tecnologias
- Java 17 · Spring Boot 3.2 · Spring Data JPA · H2 · Maven

## 📦 Como executar
```bash
git clone https://github.com/Baldonnnnn/agenda-api.git
cd agenda-api && ./mvnw spring-boot:run
```
API em `http://localhost:8082` (4 contatos pré-cadastrados)

## 📋 Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/contatos` | Listar todos |
| GET | `/api/contatos?nome=João` | Buscar por nome |
| GET | `/api/contatos?grupo=Trabalho` | Filtrar por grupo |
| GET | `/api/contatos/favoritos` | Listar favoritos |
| GET | `/api/contatos/{id}` | Buscar por ID |
| POST | `/api/contatos` | Criar contato |
| PUT | `/api/contatos/{id}` | Atualizar |
| PATCH | `/api/contatos/{id}/favorito` | Favoritar/desfavoritar |
| DELETE | `/api/contatos/{id}` | Deletar |

## 💡 Conceitos demonstrados
- Busca dinâmica por nome e grupo
- Toggle de favorito com `PATCH`
- Filtros via `@RequestParam`
