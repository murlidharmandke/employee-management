# Employee Management Backend

Spring Boot backend for managing employee records.

## Requirements

- Java 21
- Maven (or the included Maven Wrapper)
- PostgreSQL for local/runtime use

## Configuration

The application reads database settings from environment variables:

```properties
DB_URL=jdbc:postgresql://localhost:5432/employee_management
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

Set these values in your shell or in a local `.env` file. `.env` is ignored by Git.

Example `.env`:

```text
DB_URL=jdbc:postgresql://localhost:5432/employee_management
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

Do not commit real database credentials.

## Run locally

From the project directory:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The default port is `8080`.

## Tests

Tests use an isolated H2 in-memory database and do not require the production PostgreSQL/Neon database.

```bash
./mvnw test
```

Run the same build-and-test command used by CI:

```bash
./mvnw clean verify
```

On Windows:

```powershell
.\mvnw.cmd clean verify
```

## GitHub Actions CI

The workflow in `.github/workflows/backend-ci.yml` runs on pushes and pull requests targeting `master`.

It uses H2 test configuration, so database credentials are not required for the current test suite.

If production database integration tests are added later, configure database secrets in GitHub and ensure the workflow uses the intended repository/environment secret scope.

## Build

```bash
./mvnw clean package
```
