# Spring Boot Caching

A Spring Boot project for learning how application caching works. The repository is currently a starter application; the two caching examples described below are planned and are not implemented yet.

## Planned examples

- **Server caching** — in-process caching within a single application instance.
- **Distributed caching with Redis** — shared cache data stored in Redis for use across application instances.

## Current project contents

The current source is a minimal Spring Boot application with the Spring Cache and Spring MVC dependencies. It does not yet include cache configuration, cacheable service methods, API endpoints, Redis configuration, or the `ServerCaching` and `DistributedCaching` example folders.

## Requirements

- Java 25
- Maven (or use the included Maven Wrapper)

## Run

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

## Test

On Windows:

```powershell
.\mvnw.cmd test
```

On macOS or Linux:

```bash
./mvnw test
```
