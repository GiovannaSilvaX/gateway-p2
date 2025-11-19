# Aplicação com JWT e Gateway

Este repositório contém uma aplicação desenvolvida para a matéria de Programação Multiplataforma da Fatec Zona Leste que demonstra o uso de JSON Web Tokens (JWT) para autenticação e autorização, juntamente com um API Gateway para rotear as solicitações para diferentes serviços.

## Estrutura do Projeto
- `gateway/`: Contém o código do API Gateway que roteia as solicitações para os serviços apropriados.
- `login-service/`: Serviço responsável pela autenticação dos usuários e geração de tokens JWT.

## Tecnologias Utilizadas
- Java 21
- Spring Boot
- Spring Security
- Spring Cloud Gateway
- JWT (JSON Web Tokens)
- Docker

## Configuração do Ambiente
### Requisitos
- Docker

### Variáveis de Ambiente
#### Gateway
- `AUTH_SERVICE_URL`: URL do serviço de autenticação.
- `JWT_SECRET_KEY`: Chave secreta utilizada para assinar os tokens JWT.

## Fluxo de uma requisição

### /login
1. O cliente envia uma requisição de login para o endpoint `/login` do Gateway.
2. O gateway verifica que o endpoint `/login` está permitido sem autenticação.
3. A requisição é roteada para o `login-service`.
4. O `login-service` valida as credenciais do usuário.
5. Se as credenciais forem válidas, o `login-service` gera um token JWT e retorna para o cliente

### /login/protegida
1. O cliente envia uma requisição para o endpoint `/login/protegida` do Gateway, incluindo o token JWT no cabeçalho de autorização.
2. O gateway verifica o token JWT.
3. Se o token for válido, a requisição é roteada para o `login-service`.
4. O `login-service` processa a requisição e retorna a resposta para o cliente.

## Como executar o projeto
1. Clone este repositório
2. Navegue até o diretório do projeto
3. Execute o comando abaixo para construir e iniciar os containers Docker:
   ```bash
   docker-compose up --build
   ```
4. O gateway estará disponível em `http://localhost:8080` e o serviço de login somente através do gateway.

## Testando a aplicação

### /login
Envie uma requisição POST para `http://localhost:8080/login` com o corpo
```json
{
    "username": "admin",
    "password": "senha123"
}
```

### /login/protegida
Envie uma requisição GET para `http://localhost:8080/login/protegida`
Inclua o token JWT no cabeçalho de autorização
```
Authorization: Bearer <seu_token_jwt>
```
