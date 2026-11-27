# ecom

The start of a Spring Boot e-commerce backend. So far it's the generated skeleton: the `EcomApplication` entry
point, with Spring Web, Spring Data JPA, Bean Validation and an in-memory H2 database configured. There are no
entities or endpoints yet.

## Run it

Needs Java 21.

```bash
./mvnw spring-boot:run
```

It starts on http://localhost:8080. The H2 console is at http://localhost:8080/h2 (JDBC URL `jdbc:h2:mem:theecom`,
user `sa`, no password).

```bash
./mvnw test
```
