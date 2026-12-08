# Assumptions

## Calculator and domain behavior

- **Null plan types:** The starter throws a `NullPointerException` because it calls `planType.equals(...)`. The README says unknown plan types earn nothing and that invalid input handling is not required. I assume a null plan type should be treated as an unknown plan, produce zero interest, and remain unchanged; this is a defensive interpretation for the domain and will be added without changing known-plan behavior.
- **Unknown plan types:** I assume plan names are case-sensitive and exact matches only (`basic`, `student`, and `premium`); all other values earn zero interest.
- **Repeated updates:** I assume every POST call executes the calculator once against all deposits and adds a month of interest again when eligible, because the existing method has no idempotency or `lastInterestAppliedDate` guard.
- **Future or pre-opening dates:** I assume any supplied date is valid and is passed directly to `ChronoUnit.DAYS.between(openedDate, asOfDate)`; negative ages and dates before opening therefore earn no interest under the starter rules.
- **Interest calculation precision:** I assume balances remain `Double` at the starter-code boundary and persistence/API values use `BigDecimal` or fixed decimal strings; the existing `RoundingMode.HALF_UP` behavior must not be reimplemented in tests.

## API behavior

- **POST response:** The brief does not specify a response body or status. I assume `204 No Content` after a successful update.
- **Optional date format:** I assume `date` uses ISO-8601 `YYYY-MM-DD`, matching a Java `LocalDate` and the README guardrail.
- **Default date and timezone:** I assume an omitted `date` resolves through an injectable `Clock` using the JVM application's UTC timezone and `LocalDate.now(clock)`.
- **Malformed date input:** I assume Spring's standard `400 Bad Request` behavior is sufficient; custom validation or error envelopes are not required.
- **GET ordering:** I assume deposits are returned in ascending `id` order and nested withdrawals in ascending `id` order for deterministic responses.
- **Pagination:** I assume the GET endpoint returns the complete result set because the brief does not specify pagination or a maximum page size.
- **Withdrawal representation:** I assume each nested withdrawal contains `id`, `amount`, and `date`; `timeDepositId` is omitted because it is already represented by the parent deposit relationship.
- **Withdrawal mutation:** I assume there is no API endpoint or operation to create, update, or delete withdrawals because exactly two business endpoints are required.
- **Single currency:** I assume no currency field is stored or returned because the brief explicitly assumes a single currency.

## Persistence

- **Decimal DDL:** I assume `NUMERIC(19, 2)` for both deposit balances and withdrawal amounts, keeping monetary values at exactly two decimal places.
- **Table identifiers:** I assume PostgreSQL table and column names are quoted or otherwise mapped exactly as camel-case names: `timeDeposits`, `withdrawals`, `planType`, `openedDate`, `lastInterestAppliedDate`, `timeDepositId`.
- **PostgreSQL database:** I assume the Spring application uses PostgreSQL and environment properties may provide the host, port, database name, username, and password.
- **Seed timing:** I assume Flyway inserts seed data once during migration and the application does not re-run or reset seed data at startup.
- **Seed IDs:** I assume seed records use stable explicit IDs so tests and API examples are predictable.
- **Seed mix:** I assume the seed data includes basic, student, premium, and unknown plans, plus deposits below and above age boundaries and at least one withdrawal-bearing deposit.
- **Foreign-key deletion:** I assume withdrawals are cascade-deleted with their deposit because withdrawals belong to a deposit and no independent withdrawal lifecycle is exposed.

## Architecture and testing

- **Hexagonal boundaries:** I assume pure domain classes use no Spring or JPA annotations and application ports isolate domain/use-case logic from REST and database adapters.
- **Starter preservation:** I assume `org.ikigaidigital.TimeDeposit` and `org.ikigaidigital.TimeDepositCalculator.updateBalance` remain source-compatible and are not modified; extensibility is introduced alongside them in domain/application packages.
- **Testcontainers:** I assume PostgreSQL integration tests use Testcontainers, while characterization tests for the starter calculator remain local and require no Docker.
- **Swagger UI:** I assume springdoc provides Swagger UI and OpenAPI access; no custom health endpoint is needed.
- **AI usage:** I assume `AI_USAGE.md` will record the actual agent setup, model, and subscription/API spend used for the implementation rather than inventing unavailable cost details.
