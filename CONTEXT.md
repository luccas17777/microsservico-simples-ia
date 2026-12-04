# Contexto do Desenvolvimento

## Objetivo

Desenvolver o Microsserviço A: API REST de gerenciamento de pessoas, consumida por outro microsserviço Java 21. Requisitos funcionais e de processo estão em `AGENTS.md`.

## Estado verificado

- Branch de trabalho: `develop`, conforme esclarecimento do usuário. Não trabalhar diretamente em `main`.
- JDK 21 está instalado. Maven 3.10.2 está em `C:\Program Files\Apache\Maven\apache-maven-3.10.2`.
- Os arquivos não rastreados preexistentes `.idea/`, `AGENTS.md` e `CONTEXT.md` foram preservados; `.idea/` não foi alterado.
- `.idea/` agora está excluída pelo `.gitignore` da raiz e permanece local, fora do Git.

## Diretrizes técnicas acordadas

- Java 21, Spring Boot, Maven, Spring Web, Spring Data JPA, H2, Validation e Lombok.
- Camadas: `controller`, `service`, `repository`, `entity` e `dto`.
- Entidade Pessoa: `id`, `nome`, `email`, `cidade`.
- CRUD em `/api/v1/pessoas` e `/api/v1/pessoas/{id}`, com validação, tratamento de exceções, testes automatizados e documentação no README.
- JWT e RabbitMQ estão fora do escopo atual.

## Implementação atual

- Criado projeto Maven com Spring Boot 3.4.5 e Java 21, usando Spring Web, Data JPA, H2, Validation e Lombok.
- CRUD implementado nas camadas controller, service, repository, entity e dto. Rotas: `GET/POST /api/v1/pessoas` e `GET/PUT/DELETE /api/v1/pessoas/{id}`.
- DTO valida campos obrigatórios, formato do email e limites de tamanho. Validação, JSON inválido e parâmetros com formato incorreto retornam 400; pessoa ausente retorna 404. Criação retorna 201 sem cabeçalho `Location`, com status declarado por anotação no controller; exclusão retorna 204.
- H2 configurado em memória; console disponível em `/h2-console`.
- Testes de integração HTTP cobrem CRUD e validação. `mvn test` passou após a alteração de resposta do POST: 2 testes, 0 falhas, 0 erros, 0 ignorados.
- README documenta execução, configuração H2, endpoints, exemplos e testes.
- O POST retorna o corpo da pessoa criada com status 201 declarado por `@ResponseStatus`; não constrói URI nem variável `Location`.

## Decisões e pendências

- O usuário confirmou `develop` como branch de trabalho. `AGENTS.md` foi atualizado para registrar a correção da instrução anterior sobre `dev`.
- O plano foi apresentado e o usuário autorizou a implementação.
- Próximo passo: manter a suíte passando ao evoluir o serviço; executar `mvn test` após alterações em código ou dependências.

## Histórico deste contexto

- Testes executados em 2026-12-02; suíte aprovada. Dependências Maven foram baixadas para `.m2/repository`, pasta ignorada pelo Git.
- POST simplificado para declarar HTTP 201 por anotação e retornar diretamente o DTO, sem construção de URI/Location. README e teste existente atualizados; a suíte passou.
