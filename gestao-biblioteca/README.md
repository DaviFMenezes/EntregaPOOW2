# Gestão de Biblioteca - API REST

API para organizar o acervo de uma biblioteca e os cadastros de autores e leitores. O projeto foi desenvolvido como entrega acadêmica para demonstrar conceitos de APIs REST, persistência relacional, segurança e conteinerização. Não há interface web: a API é consumida pelo Swagger, Postman ou por outro cliente HTTP.

> **Vídeo de apresentação:** [adicione aqui o link do vídeo antes de publicar a entrega]
>
> **Repositório público:** publique este projeto em um repositório GitHub público para a entrega.

## Contexto do sistema

O sistema administra três recursos principais:

- **Autor:** nome e nacionalidade.
- **Livro:** título, ISBN, gênero, ano, quantidade e autor opcional.
- **Leitor:** nome, e-mail e telefone.

Um autor pode estar associado a vários livros (`Autor 1:N Livro`). A API também permite cadastrar usuários e autenticar para obter um token JWT. Usuários autenticados podem consultar, criar e atualizar registros; exclusões e a listagem de usuários são reservadas ao administrador.

## Tecnologias e conceitos

- Java 17 e Spring Boot 3.3
- Spring Web e endpoints REST
- Spring Data JPA e Hibernate
- PostgreSQL e migrations Flyway
- Spring Security, BCrypt, JWT assinado e autorização por papel
- Jakarta Validation, tratamento centralizado de erros e `ResponseEntity`
- DTOs para filtrar os dados expostos pela API
- SpringDoc OpenAPI / Swagger
- Docker, Docker Compose, healthcheck e volume persistente

## Requisitos

Para iniciar com contêineres, instale Docker Desktop com Docker Compose. Nesse modo não é necessário instalar Java ou PostgreSQL na máquina.

## Como iniciar

1. Na pasta `gestao-biblioteca`, copie `.env.example` para `.env`.
2. Altere as credenciais administrativas e os segredos locais do `.env`. Esses valores são somente para desenvolvimento.
3. Suba os serviços:

```bash
docker compose up --build
```

O Compose aguarda o PostgreSQL ficar saudável antes de iniciar a API. O Flyway executa as migrations na inicialização. A API estará em `http://localhost:8080/gestao-biblioteca`; a documentação interativa fica em `http://localhost:8080/gestao-biblioteca/swagger-ui.html`.

Parar os serviços sem apagar o banco:

```bash
docker compose down
```

Apagar também os dados persistidos do PostgreSQL:

```bash
docker compose down -v
```

O administrador é criado na primeira inicialização quando `APP_ADMIN_LOGIN` e `APP_ADMIN_PASSWORD` estão configurados. O cadastro público cria usuários com papel `ROLE_USER`. Se o banco já tiver um usuário com aquele login administrativo, mudar a variável não altera a senha armazenada.

## Autenticação

### Cadastrar usuário comum

`POST /gestao-biblioteca/usuario`

```json
{
  "nome": "Davi",
  "login": "davi",
  "senha": "senha-forte-123"
}
```

A senha deve ter de 8 a 72 caracteres. O sistema grava somente o hash BCrypt, nunca a senha em texto simples.

### Fazer login

`POST /gestao-biblioteca/usuario/login`

```json
{
  "login": "davi",
  "senha": "senha-forte-123"
}
```

A resposta contém `token`, `tipo` (`Bearer`) e `expiraEmSegundos` (2 horas por padrão). Nas rotas protegidas, envie:

```http
Authorization: Bearer <token>
```

Cadastro, login e Swagger são públicos. `GET /gestao-biblioteca/usuario` e operações `DELETE` exigem `ROLE_ADMIN`. As outras rotas de autores, livros e leitores exigem autenticação. Tokens são assinados com o segredo HMAC configurado em `JWT_SECRET`.

## Endpoints

Todos os caminhos abaixo têm o prefixo `/gestao-biblioteca`.

| Recurso | Método e caminho | Acesso | Descrição |
|---|---|---|---|
| Usuário | `POST /usuario` | Público | Cadastrar usuário comum |
| Usuário | `POST /usuario/login` | Público | Autenticar e receber JWT |
| Usuário | `GET /usuario` | Admin | Listar usuários sem hashes de senha |
| Autor | `GET /autor` | Autenticado | Listar autores |
| Autor | `GET /autor/{id}` | Autenticado | Buscar por ID |
| Autor | `POST /autor` | Autenticado | Criar autor |
| Autor | `PUT /autor/{id}` | Autenticado | Atualizar autor |
| Autor | `DELETE /autor/{id}` | Admin | Excluir autor |
| Autor | `GET /autor/uuid/{uuid}` | Autenticado | Buscar por UUID |
| Autor | `PUT /autor/uuid/{uuid}` | Autenticado | Atualizar por UUID |
| Autor | `DELETE /autor/uuid/{uuid}` | Admin | Excluir por UUID |
| Livro | `GET /livro` | Autenticado | Listar livros |
| Livro | `GET /livro/{id}` | Autenticado | Buscar por ID |
| Livro | `POST /livro` | Autenticado | Criar livro |
| Livro | `PUT /livro/{id}` | Autenticado | Atualizar livro |
| Livro | `DELETE /livro/{id}` | Admin | Excluir livro |
| Livro | `GET /livro/uuid/{uuid}` | Autenticado | Buscar por UUID |
| Livro | `PUT /livro/uuid/{uuid}` | Autenticado | Atualizar por UUID |
| Livro | `DELETE /livro/uuid/{uuid}` | Admin | Excluir por UUID |
| Livro | `GET /livro/por-autor/{autorId}` | Autenticado | Listar livros de um autor |
| Leitor | `GET /leitor` | Autenticado | Listar leitores |
| Leitor | `GET /leitor/{id}` | Autenticado | Buscar por ID |
| Leitor | `POST /leitor` | Autenticado | Criar leitor |
| Leitor | `PUT /leitor/{id}` | Autenticado | Atualizar leitor |
| Leitor | `DELETE /leitor/{id}` | Admin | Excluir leitor |
| Leitor | `GET /leitor/uuid/{uuid}` | Autenticado | Buscar por UUID |
| Leitor | `PUT /leitor/uuid/{uuid}` | Autenticado | Atualizar por UUID |
| Leitor | `DELETE /leitor/uuid/{uuid}` | Admin | Excluir por UUID |

Criações retornam `201 Created` com `Location`; exclusões retornam `204 No Content`. Registros inexistentes retornam `404`, dados inválidos `400`, credenciais inválidas ou token ausente `401`, falta de permissão `403` e conflitos de integridade `409`.

### Exemplo de livro

`POST /gestao-biblioteca/livro` com token Bearer:

```json
{
  "titulo": "Dom Casmurro",
  "isbn": "978-85-01-00001-1",
  "genero": "Romance",
  "anoPublicacao": 1899,
  "quantidade": 5,
  "autorId": 1
}
```

`autorId` é opcional para permitir livros sem vínculo com autor.

## Testar com Postman

Importe os dois arquivos da pasta [`postman/`](postman/):

- `Gestao Biblioteca API.postman_collection.json`
- `Gestao Biblioteca Local.postman_environment.json`

Se necessário, ajuste `baseUrl`, `adminLogin` e `adminPassword` no environment para os mesmos valores do `.env`. Rode **Login administrador** para salvar um token com permissão administrativa. A collection também inclui cadastro e login de usuário comum para demonstrar acesso autenticado e autorização. IDs e UUIDs são salvos automaticamente depois das chamadas de criação. Troque o `userLogin` no environment se cadastrar de novo um login já existente.

As chamadas de exclusão estão incluídas para demonstrar autorização; use registros de teste. Um autor associado a livros não pode ser removido enquanto esses livros mantiverem a referência.

## Estrutura do projeto

```text
src/main/java/.../controller   Endpoints HTTP
src/main/java/.../service      Regras da aplicação e transações
src/main/java/.../model        Entidades JPA e repositórios
src/main/java/.../dto           Contratos de entrada e saída
src/main/java/.../security      JWT, filtro e configuração de acesso
src/main/resources/db/migration Migrations versionadas do Flyway
postman/                        Collection e environment para testes
Dockerfile                      Imagem multi-stage da API
docker-compose.yml              API e PostgreSQL
```

## Banco e migrations

O Compose cria o banco `gestaobiblioteca`. O Flyway aplica as migrations `V1` (tabelas-base), `V2` (relacionamento entre livros e autores) e `V3` (usuários e papéis). A coluna `autor_id` aceita `NULL` para preservar livros anteriores sem vínculo.

## Publicação no GitHub

O `.gitignore` exclui `.env`, diretórios de build e configurações locais. Publique `.env.example`, nunca publique `.env` com credenciais reais. Antes de entregar, substitua o link do vídeo no início do README e confirme que o repositório está público.
