# Microsserviço A: gerenciamento de pessoas

API REST em Java 21 e Spring Boot para cadastro e consulta de pessoas, destinada ao consumo por outro microsserviço Java. A aplicação usa Maven, Spring Web, Spring Data JPA, H2, Validation e Lombok.

## Executar

Requisitos: JDK 21 e Maven 3.9 ou superior.

```bash
mvn spring-boot:run
```

A API inicia em `http://localhost:8080`. O H2 em memória é reiniciado quando a aplicação para. O console H2 fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:pessoasdb`, usuário `sa`, senha vazia).

## Pessoa e validações

A representação contém `id`, `nome`, `email` e `cidade`. Nos endpoints de criação e atualização, `nome`, `email` e `cidade` são obrigatórios; email deve ter formato válido. Nome aceita até 150 caracteres, email até 254 e cidade até 100.

Erros de validação retornam HTTP 400, pessoa inexistente retorna HTTP 404 e corpo ausente ou JSON inválido retorna HTTP 400. O corpo de erro contém `timestamp`, `status`, `error`, `message`, `path` e `validationErrors`.

## Endpoints

| Método | Caminho | Resultado |
| --- | --- | --- |
| GET | `/api/v1/pessoas` | Lista pessoas (200) |
| GET | `/api/v1/pessoas/{id}` | Busca pessoa por ID (200; 404 se não existir) |
| POST | `/api/v1/pessoas` | Cria pessoa (201) |
| PUT | `/api/v1/pessoas/{id}` | Atualiza pessoa (200; 404 se não existir) |
| DELETE | `/api/v1/pessoas/{id}` | Exclui pessoa (204; 404 se não existir) |

Exemplo de criação:

```bash
curl -i -X POST http://localhost:8080/api/v1/pessoas \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Ana Silva","email":"ana@example.com","cidade":"São Paulo"}'
```

Resposta (o `id` é gerado pelo serviço):

```json
{
  "id": 1,
  "nome": "Ana Silva",
  "email": "ana@example.com",
  "cidade": "São Paulo"
}
```

Para listar, use `curl http://localhost:8080/api/v1/pessoas`. Para consultar, atualizar ou excluir, substitua `{id}` pelo identificador retornado; o PUT recebe o mesmo JSON do POST.

## Testes

```bash
mvn test
```

Os testes de integração exercitam o CRUD HTTP, respostas para recurso inexistente e validação de entrada.
