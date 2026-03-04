Projeto Frontend
Esté repositório contém uma aplicação frontend em Node V. 22.18.0 e npm 10.9.3 buildada via Docker.

Rodando projeto
docker build -t react-ts-app .
docker run -p 3000:80 react-ts-app

acesso
http://localhost:3000

Projeto Backend
Este repositório contém uma aplicação backend em Java 21 com Spring Boot, conectada a um banco PostgreSQL via Docker, e documentada com Swagger.

Stack

- Java 21
- Spring Boot
- PostgreSQL
- Docker / Docker Compose
- Swagger (para documentação e testes de API)

Pré-requisitos
- Docker
   instalado

- Docker Compose
   instalado

- Java 21

Rodando o projeto

Clone o repositório

git clone https://github.com/OtavioIdem/guaraniTest.git
ou por ssh
git clone git@github.com:OtavioIdem/guaraniTest.git

Acesse a pasta raiz
Esta é a pasta que contém o arquivo docker-compose.yml.

cd ./testeBackend

Suba os containers via Docker Compose

docker-compose up --build

O que acontece

Um container com PostgreSQL será criado.
A aplicação Spring Boot será construída e iniciada em outro container.
A aplicação estará rodando e conectada automaticamente ao banco de dados.

Acesse a API e documentação

Swagger UI: http://localhost:8080/swagger-ui.html

Endpoint padrão da aplicação: http://localhost:8080

Parando o projeto

Para parar e remover os containers:

docker-compose down

Para rebuildar a aplicação após alterações:

docker-compose up --build
