# Nexora Commerce Platform

Nexora is a distributed e-commerce platform built with Java 21, Spring Boot, PostgreSQL, and Maven. It is intended to grow into independently deployable services for product, order, inventory, payment, and customer-notification workflows, connected asynchronously through Apache Kafka.

The project explores event-driven communication, transaction management, fault tolerance, idempotency, eventual consistency, and distributed data management.

## Project layout

```text
src/
  main/
    java/com/nexora/commerce/
      NexoraCommerceApplication.java
      user/
        controller/
        dto/
        entity/
        enums/
        mapper/
        repository/
        service/
        UserNotFoundException.java
    resources/application.properties
  test/
    java/com/nexora/commerce/
    resources/application.properties
pom.xml
mvnw
```

## Build and test

Run the test suite with the Maven wrapper:

```bash
./mvnw test
```

The tests use an in-memory H2 database and do not require a local PostgreSQL instance.

## Run locally

Start PostgreSQL with a database named `nexora`, then run:

```bash
./mvnw spring-boot:run
```

The application connects to `jdbc:postgresql://localhost:5432/nexora` by default, using `nexora` as the username and password. Override the connection with `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`.
