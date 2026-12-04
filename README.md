
# Bookstore Management System

Spring Boot REST API for bookstore management.

## Prerequisites

- Java 17
- Maven (or use included `mvnw.cmd`)
- MySQL

## Configuration

Real secrets must be provided through environment variables. Do not commit `src/main/resources/application.yaml`.

Required environment variables:

- `DB_URL` - JDBC URL for MySQL (example format: `jdbc:mysql://localhost:3306/bookstore_db?createDatabaseIfNotExist=true`)
- `DB_USERNAME` - database username
- `DB_PASSWORD` - database password
- `JWT_SECRET` - JWT signing secret; must be at least 32 bytes when UTF-8 encoded

## Windows PowerShell Setup

1. Copy the example config:

```powershell
Copy-Item .\src\main\resources\application.yaml.example .\src\main\resources\application.yaml
```

2. Set environment variables for the current PowerShell session (replace placeholders with your values):

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/bookstore_db?createDatabaseIfNotExist=true"
$env:DB_USERNAME = "your_db_username"
$env:DB_PASSWORD = "your_db_password"
$env:JWT_SECRET = "your_jwt_secret_at_least_32_bytes_long"
```

3. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Run tests:

```powershell
.\mvnw.cmd test
```

Notes:

- `src/main/resources/application.yaml` is ignored by Git and should remain local only.
- For a persistent user-level environment variable, use `setx NAME "value"` and open a new PowerShell session. Avoid storing secrets in shell history or committed files.
