📋 API de Gerenciamento de Estoque de Carros
Esta é uma API REST desenvolvida com Java Spring Boot para gerenciar o estoque de veículos. O projeto foca em boas práticas de desenvolvimento, como o uso de DTOs e separação de camadas.

🛠️ Tecnologias Utilizadas
Java 17

Spring Boot 3

Spring Data JPA (Persistência de dados)

PostgreSQL (Banco de dados)

Lombok (Produtividade com @Builder e @Data)

Docker & Docker Compose (Containerização)

🚀 Funcionalidades (CRUD)
Cadastro de veículos com verificação de duplicidade por nome.

Listagem e busca por ID com retorno de DTO.

Atualização de dados cadastrais.

Exclusão de veículos do estoque.

Formatação de datas e valores para o padrão brasileiro.

📦 Como rodar o projeto localmente
Para subir o banco de dados PostgreSQL na porta 5455, utilize o comando abaixo na raiz do projeto:

Bash

docker-compose up -d
A aplicação será executada na porta 8085.

💡 Próximos Passos (Roadmap)
[ ] Implementação de Global Exception Handler para tratamento de erros customizados.

[ ] Documentação interativa com Swagger (OpenAPI).

[ ] Segurança e autenticação com Spring Security & JWT.

[ ] Dockerização completa da aplicação.
