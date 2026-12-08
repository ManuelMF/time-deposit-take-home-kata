# AI Usage

## Agent setup

This project used a single GitHub Copilot coding agent inside VS Code as the AI-assisted development workflow.

The agent helped with:

- Characterizing the starter Java calculator with literal JUnit 5 expectations.
- Reviewing the README and recording ambiguities in `ASSUMPTIONS.md`.
- Designing and implementing the pure Java domain policies and Hexagonal Architecture ports.
- Creating Flyway migrations, JPA entities, mappers, and repository adapters.
- Implementing the Spring REST controller and Swagger/OpenAPI configuration.
- Adding unit, MockMvc, and PostgreSQL Testcontainers integration tests.
- Running Maven verification and correcting compilation or test failures.

The repository's existing starter calculator and Maven project configuration remained the source of truth for behavior and build constraints.

## Models used

- MAI Code 2 Flash

No separate specialist or sub-agent workflow was used for implementation.

## Cost

- Approximate direct API spend: `$0.00`
- Approximate token usage: Not exposed or recorded by the available session tools.
- Billing model: This session was used through the VS Code GitHub Copilot environment; no separate metered API usage was configured or requested.

## Validation performed

The implementation was verified with Maven:

```powershell
cd java
mvn test
```

PostgreSQL integration tests use Testcontainers and skip cleanly when Docker is unavailable. With Docker running, the integration suite validates migrations, seed data, database constraints, repository operations, and REST endpoints.
