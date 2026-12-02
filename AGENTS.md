# Repository Guidelines

## Project Structure & Module Organization

Application code is under `src/main/java/com/example/microsservicosimplesia/`, grouped into `controller`, `service`, `repository`, `entity`, `dto`, and `exception`. Runtime configuration is in `src/main/resources/application.properties`; integration tests are in `src/test/java`. The root contains the Maven build (`pom.xml`), `README.md`, and this guide.

## Build, Test, and Development Commands

Run commands from the repository root with JDK 21 and Maven:

- `mvn spring-boot:run` starts the API on port 8080.
- `mvn test` runs the automated test suite.
- `mvn package` builds the executable artifact.

## Coding Style & Naming Conventions

Use Java 21, four spaces for indentation, `UpperCamelCase` for classes and records, and `lowerCamelCase` for methods and fields. Keep package names lowercase and organize new code in the existing layers. Use constructor injection and keep HTTP concerns in controllers. Do not commit generated `target/` output, local Maven cache `.m2/`, credentials, or machine-specific settings.

## Testing Guidelines

Tests use JUnit 5, Spring Boot Test, and MockMvc. Name test classes `*Test` and cover API behavior, validation, and error responses. Run the suite with `mvn test` before submitting changes.

## Commit & Pull Request Guidelines

The available history does not establish a repository-specific commit convention. Use short, imperative commit subjects (for example, `Add health endpoint`). Pull requests should explain the change and motivation, list verification commands and results, link related issues when available, and include request or response examples for API changes.

## Security & Configuration

Keep credentials and machine-specific configuration out of version control. Provide safe example configuration with placeholders and validate required settings when the service starts.

## Microsserviço A: Pessoas

O objetivo do projeto é fornecer uma API REST de gerenciamento de pessoas para consumo por outro microsserviço Java 21. Use Java 21, Spring Boot, Maven, Spring Web, Spring Data JPA, H2, Validation e Lombok. Organize o código em camadas `controller`, `service`, `repository`, `entity` e `dto`. A entidade Pessoa contém `id`, `nome`, `email` e `cidade`.

Implemente os endpoints `GET /api/v1/pessoas`, `GET /api/v1/pessoas/{id}`, `POST /api/v1/pessoas`, `PUT /api/v1/pessoas/{id}` e `DELETE /api/v1/pessoas/{id}` como CRUD. Inclua validação de entrada e tratamento consistente de exceções. Crie testes automatizados e documente os endpoints e exemplos de uso no `README.md`. Não implemente JWT ou RabbitMQ nesta etapa.

## Fluxo de Trabalho para Implementações

Antes de iniciar uma implementação, examine a estrutura, as instruções e o estado Git do repositório. Apresente ao usuário um plano de implementação claro e aguarde autorização antes de alterar arquivos de código. Trabalhe exclusivamente na branch `develop`; nunca faça alterações diretamente na `main`. Se `develop` não estiver disponível, informe o impedimento e peça orientação, sem mudar de branch por conta própria. Após a implementação autorizada, explique as alterações realizadas e informe os testes executados e seus resultados.

## Gerenciamento de Contexto e Continuidade

`CONTEXT.md` é a referência resumida do estado atual do desenvolvimento, mas não substitui código, testes ou histórico Git como evidência. No início de cada sessão, leia `AGENTS.md` e `CONTEXT.md`; antes de implementar, consulte o que já existe. Após concluir uma tarefa, atualize `CONTEXT.md` com alterações relevantes de arquitetura, dependências, endpoints e decisões técnicas, além de problemas pendentes e próximos passos. Só registre algo como concluído após verificar sua implementação. Preserve decisões anteriores ou justifique mudanças. Mantenha o arquivo objetivo, sem transcrever conversas ou duplicar informações. Não use o contexto como substituto para verificar o estado real do repositório.
