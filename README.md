# Innowise Interview Prep – Java 21 & Spring Boot 3

Dieses Repository enthält **praxisnahe Programmier- und SQL-Übungsaufgaben** passend zu [`plan_kurz.md`](./plan_kurz.md) für dein technisches Interview am **08.12.**

Alle Aufgaben sind nach dem Prinzip **Test-Driven Practice** aufgebaut:
1. Lies die Aufgabenbeschreibung unter `exercises/`.
2. Implementiere die mit `// TODO (Aufgabe ...)` markierten Stellen unter `src/main/java/com/innowise/prep/`.
3. Starte den passenden JUnit-5-Test (`mvn test -Dtest=...`), bis alle Tests grün sind.
4. Vergleiche deinen Code mit den Musterlösungen unter `solutions/MUSTERLOESUNGEN.md` und übe, deine Lösung **laut zu erklären**.

---

## Voraussetzungen

- **Java 21** (JDK 21, z. B. Temurin / Corretto / Oracle)
- **Maven 3.9+** (oder direkt in IntelliJ IDEA öffnen — `pom.xml` wird automatisch erkannt)
- Keine lokale PostgreSQL-Installation nötig: Alle Übungen und SQL-Tests laufen direkt gegen eine **H2-In-Memory-Datenbank im PostgreSQL-Modus**.

---

## Empfohlene Reihenfolge (nach `plan_kurz.md`)

### Sonntag – Kernwissen (Java Core → Spring Boot → SQL)

| Block | Aufgabenblatt | Code-Paket | Test ausführen |
| --- | --- | --- | --- |
| **1. Java Core** | [`exercises/01-java-core.md`](./exercises/01-java-core.md) | `src/main/java/com/innowise/prep/javacore/` | `mvn test -Dtest=JavaCoreExercisesTest,ConcurrencyExercisesTest` |
| **2. Spring Boot & JPA** | [`exercises/02-spring-boot-rest-jpa.md`](./exercises/02-spring-boot-rest-jpa.md) | `src/main/java/com/innowise/prep/spring/` | `mvn test -Dtest=OrderServiceUnitTest,OrderControllerTest,OrderJpaAndNPlusOneTest` |
| **3. SQL-Abfragen** | [`exercises/03-sql-abfragen.md`](./exercises/03-sql-abfragen.md) | `src/main/java/com/innowise/prep/sql/` | `mvn test -Dtest=SqlExercisesTest` |

### Montag – Architektur, Broker & Mock Interview

| Block | Aufgabenblatt | Code-Paket | Test ausführen |
| --- | --- | --- | --- |
| **4. Microservices & Resilience** | [`exercises/04-microservices-resilience.md`](./exercises/04-microservices-resilience.md) | `src/main/java/com/innowise/prep/messaging/SimpleCircuitBreaker.java` | `mvn test -Dtest=ResilienceAndBrokerExercisesTest` |
| **5. Message Brokers** | [`exercises/05-message-brokers.md`](./exercises/05-message-brokers.md) | `src/main/java/com/innowise/prep/messaging/IdempotentEventProcessor.java` | `mvn test -Dtest=ResilienceAndBrokerExercisesTest` |
| **6. Top 15 Mock-Fragen** | [`exercises/06-mock-interview-cheatsheet.md`](./exercises/06-mock-interview-cheatsheet.md) | Laut üben nach der 4-Schritte-Antwortformel | — |

---

## Nützliche Befehle

```bash
# Prüfen, ob alles sauber kompiliert (Java 21)
mvn test-compile

# Einzelnen Testblock starten
mvn test -Dtest=JavaCoreExercisesTest
mvn test -Dtest=OrderControllerTest
mvn test -Dtest=OrderJpaAndNPlusOneTest
mvn test -Dtest=SqlExercisesTest
mvn test -Dtest=ResilienceAndBrokerExercisesTest

# Spring Boot App lokal starten (Port 8080, H2-Konsole unter /h2-console)
mvn spring-boot:run
```

## Musterlösungen

Wenn du feststeckst oder deine Lösung abgleichen möchtest, findest du alle vollständigen Lösungen inklusive typischer Interview-Nachfragen in [`solutions/MUSTERLOESUNGEN.md`](./solutions/MUSTERLOESUNGEN.md).
