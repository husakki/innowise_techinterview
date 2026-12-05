# Vorbereitungsplan: Technisches Interview – Innowise Java Developer

## Ziel

Du sollst im technischen Interview überzeugen als Java-Backend-Entwickler:in mit solidem Verständnis von:

- Java Core und OOP
- Spring Boot und dem Spring-Ökosystem
- Microservices und REST-APIs
- SQL-Datenbanken und Datenmodellierung
- Grundlagen von Message Brokers (Kafka, RabbitMQ, ActiveMQ)
- Tests, Codequalität und typische Interviewfragen

Die Stelle verlangt laut Ausschreibung besonders: Java Core, Microservices, Spring Boot/Data/Cloud, Message Brokers sowie SQL/NoSQL. [2][10]

## Priorisierung

| Thema | Priorität | Zeitanteil | Warum |
| --- | ---: | ---: | --- |
| Java Core | Hoch | 35 % | Basis für fast alle technischen Fragen |
| Spring Boot & Spring | Hoch | 30 % | Kernanforderung der Stelle |
| SQL & Datenbanken | Mittel-Hoch | 15 % | Wird häufig praktisch und konzeptionell gefragt |
| Microservices & Architektur | Mittel | 10 % | Direkt in der Stellenbeschreibung genannt |
| Message Brokers | Mittel-Niedrig | 7 % | Wichtig, aber nicht dein Hauptfokus |
| Tests, Git, DevOps-Basics | Niedrig | 3 % | Zeigt professionelles Arbeiten |

## Woche 1: Java Core

### Lernziele

Du kannst Java-Konzepte nicht nur benennen, sondern an Beispielen erklären und kleine Aufgaben lösen.

### Themen

- Primitive Datentypen, Wrapper-Klassen, Autoboxing
- String, StringBuilder, StringBuffer
- OOP: Klassen, Objekte, Vererbung, Interfaces, abstrakte Klassen
- `equals()`, `hashCode()`, `toString()`
- Exceptions: checked vs. unchecked, `try-catch-finally`, `try-with-resources`
- Collections: `List`, `Set`, `Map`, `ArrayList`, `LinkedList`, `HashMap`, `TreeMap`
- `Comparable` und `Comparator`
- Generics
- Lambdas und Functional Interfaces
- Stream API: `filter`, `map`, `collect`, `reduce`, `sorted`, `groupingBy`
- Optional
- Multithreading: `Thread`, `Runnable`, `ExecutorService`, `synchronized`, `volatile`, `ConcurrentHashMap`
- Java Memory Model: Stack, Heap, Garbage Collection, Referenzen
- Java-Versionen: wichtige Neuerungen ab Java 8, insbesondere Records, `var`, Switch Expressions, Text Blocks

### Praktische Aufgaben

- Implementiere eine kleine Anwendung: zum Beispiel eine Bibliothek, ein Bestellsystem oder eine Todo-API.
- Schreibe mindestens 10 Stream-Übungen: Filtern, Gruppieren, Sortieren, Summieren.
- Erkläre den Unterschied zwischen `HashMap` und `TreeMap`.
- Erkläre, wann du `ArrayList` und wann `LinkedList` verwenden würdest.
- Schreibe eine eigene `equals()`- und `hashCode()`-Implementierung.

### Typische Interviewfragen

- Was ist der Unterschied zwischen `==` und `equals()`?
- Warum braucht `HashMap` sowohl `equals()` als auch `hashCode()`?
- Was ist der Unterschied zwischen Interface und abstrakter Klasse?
- Was passiert bei einer `NullPointerException`?
- Was ist der Unterschied zwischen `final`, `finally` und `finalize()`?
- Was sind checked und unchecked Exceptions?
- Was ist Immutable?
- Was ist der Unterschied zwischen `ArrayList` und `LinkedList`?
- Was macht `volatile`?
- Was ist ein Deadlock?

## Woche 2: Spring Boot und Spring

### Lernziele

Du kannst eine REST-API mit Spring Boot bauen, erklären und über typische Spring-Konzepte sprechen.

### Themen

- Dependency Injection und Inversion of Control
- `@Component`, `@Service`, `@Repository`, `@Controller`, `@RestController`
- `@Autowired`, Constructor Injection, `@Qualifier`, `@Primary`
- Spring Boot Auto-Configuration
- `application.properties` und `application.yml`
- Profiles: `dev`, `test`, `prod`
- REST-Controller: `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- Request Parameter, Path Variables, Request Body
- DTOs und Mapper
- Validation mit `@Valid`, `@NotNull`, `@Size`, `@Email`
- Exception Handling mit `@RestControllerAdvice` und `@ExceptionHandler`
- Spring Data JPA
- Entities, Repositories, Relationships
- `@Transactional`
- Lazy vs. Eager Loading
- N+1 Problem
- Spring Security: Grundverständnis von Authentication und Authorization
- Spring Cloud: nur konzeptionell, insbesondere Service Discovery, Config Server, API Gateway, Circuit Breaker

### Mini-Projekt

Baue eine kleine Spring-Boot-Anwendung, zum Beispiel:

- User- und Order-Verwaltung
- CRUD-Endpunkte
- PostgreSQL oder H2-Datenbank
- DTOs
- Validierung
- Globales Exception Handling
- Unit- und Integrationstests

Das Projekt sollte mindestens diese Endpunkte haben:

- `GET /users`
- `GET /users/{id}`
- `POST /users`
- `PUT /users/{id}`
- `DELETE /users/{id}`

### Typische Interviewfragen

- Was ist Dependency Injection?
- Was ist der Unterschied zwischen `@Component`, `@Service` und `@Repository`?
- Was ist der Unterschied zwischen `@Controller` und `@RestController`?
- Was macht Spring Boot automatisch?
- Was ist ein Bean?
- Was ist der Spring Application Context?
- Was ist der Unterschied zwischen `@RequestParam`, `@PathVariable` und `@RequestBody`?
- Was macht `@Transactional`?
- Was ist Lazy Loading und wann kann es Probleme verursachen?
- Was ist das N+1-Problem?
- Wie behandelt man Exceptions in Spring Boot?
- Wie funktioniert Spring Data JPA?
- Was ist der Unterschied zwischen JPA, Hibernate und Spring Data JPA?

## Woche 3: SQL und Datenbanken

### Lernziele

Du kannst Datenbanken entwerfen, Abfragen schreiben, Performance-Probleme erklären und Transaktionen verstehen.

### SQL-Basics

- `SELECT`, `WHERE`, `ORDER BY`, `LIMIT`
- `INSERT`, `UPDATE`, `DELETE`
- `GROUP BY`, `HAVING`
- `JOIN`: `INNER JOIN`, `LEFT JOIN`, `RIGHT JOIN`, `FULL JOIN`
- `UNION` und `UNION ALL`
- Subqueries
- `CASE WHEN`
- Aggregatfunktionen: `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`
- `DISTINCT`
- Indexe
- Primary Key, Foreign Key
- Normalisierung: 1NF, 2NF, 3NF
- Transaktionen: `BEGIN`, `COMMIT`, `ROLLBACK`
- ACID
- Isolation Levels: Read Uncommitted, Read Committed, Repeatable Read, Serializable
- Deadlocks und Locking

### Datenbankdesign

Übe, ein einfaches Schema zu entwerfen, zum Beispiel:

- User
- Order
- OrderItem
- Product
- Category
- Payment

Denke dabei an:

- Primärschlüssel
- Fremdschlüssel
- Viele-zu-viele-Beziehungen
- Indizes auf häufig gefilterte Spalten
- Vermeidung von Redundanz
- Sinnvolle Datentypen

### SQL-Übungsaufgaben

- Finde alle Kunden mit mehr als drei Bestellungen.
- Finde das meistverkaufte Produkt.
- Finde Kunden, die noch keine Bestellung haben.
- Berechne den Umsatz pro Monat.
- Finde Produkte, die in keiner Bestellung vorkommen.
- Schreibe eine Abfrage mit `LEFT JOIN` und `GROUP BY`.
- Erkläre, wann ein Index sinnvoll ist und wann nicht.

### Typische Interviewfragen

- Was ist der Unterschied zwischen `INNER JOIN` und `LEFT JOIN`?
- Was ist der Unterschied zwischen `WHERE` und `HAVING`?
- Was ist ein Index und wie funktioniert er?
- Wann kann ein Index die Performance verschlechtern?
- Was ist Normalisierung?
- Was ist ACID?
- Was ist eine Transaktion?
- Was ist ein Deadlock?
- Was ist der Unterschied zwischen SQL und NoSQL?
- Wann würdest du PostgreSQL und wann MongoDB verwenden?

## Woche 4: Microservices und Architektur

### Lernziele

Du kannst erklären, warum man Microservices verwendet, welche Probleme entstehen und wie Spring dabei hilft.

### Themen

- Monolith vs. Microservices
- Vorteile und Nachteile von Microservices
- Service Communication: REST, gRPC, Message Brokers
- API Gateway
- Service Discovery
- Load Balancing
- Config Server
- Circuit Breaker
- Resilience und Fehlerbehandlung
- Distributed Systems: Netzwerkfehler, Timeouts, Retries
- Datenbank pro Service
- Event-driven Architecture
- Idempotenz
- Saga Pattern: nur Grundverständnis
- Containerisierung mit Docker: Grundlagen
- Kubernetes: nur Konzepte, falls im Interview relevant

### Typische Interviewfragen

- Was ist ein Microservice?
- Was sind Vorteile von Microservices gegenüber einem Monolithen?
- Was sind Nachteile von Microservices?
- Wie kommunizieren Microservices miteinander?
- Was ist ein API Gateway?
- Was ist Service Discovery?
- Was ist ein Circuit Breaker?
- Was ist Idempotenz?
- Wie stellst du sicher, dass ein Service bei Ausfall eines anderen Services stabil bleibt?
- Wie würdest du eine Bestellfunktion über mehrere Services hinweg designen?

## Woche 5: Message Brokers – kompakt

Du musst hier kein Experte werden. Ziel ist, die Grundidee zu verstehen, Unterschiede erklären zu können und ein einfaches Spring-Beispiel nachvollziehen zu können.

### Grundkonzepte

- Nachricht
- Producer
- Consumer
- Queue
- Topic
- Broker
- Asynchrone Kommunikation
- Event-driven Architecture
- At-least-once, at-most-once, exactly-once Delivery
- Acknowledgement
- Retry und Dead Letter Queue
- Idempotenz

### Kafka

- Topics, Partitions, Offsets
- Consumer Groups
- Producer und Consumer
- Key-basierte Partitionierung
- Retention
- Warum Kafka gut für hohe Datenmengen ist

### RabbitMQ

- Exchange
- Queue
- Binding
- Routing Key
- Direct, Fanout, Topic Exchange
- Acknowledgements
- Dead Letter Queue

### ActiveMQ

- JMS-basiert
- Queues und Topics
- Ähnelt RabbitMQ konzeptionell stärker als Kafka
- Wird oft in klassischen Enterprise-Systemen verwendet

### Spring-Integration

Lerne mindestens:

- `spring-kafka`
- `@KafkaListener`
- `KafkaTemplate`
- RabbitMQ mit Spring AMQP
- `@RabbitListener`
- Grundidee von JMS und ActiveMQ

### Typische Interviewfragen

- Warum verwendet man Message Brokers?
- Was ist der Unterschied zwischen synchroner und asynchroner Kommunikation?
- Was ist der Unterschied zwischen Kafka und RabbitMQ?
- Was ist ein Topic bei Kafka?
- Was ist eine Consumer Group?
- Was passiert, wenn ein Consumer ausfällt?
- Was ist eine Dead Letter Queue?
- Was bedeutet At-least-once Delivery?
- Wie verhindert man doppelte Verarbeitung von Nachrichten?
- Wann würdest du Kafka verwenden und wann RabbitMQ?

## Woche 6: Tests, Codequalität und Interviewvorbereitung

### Themen

- Unit Tests mit JUnit 5
- Mockito
- `@Mock`, `@InjectMocks`
- Integration Tests mit `@SpringBootTest`
- Testcontainers: Grundverständnis
- Code Reviews
- Clean Code
- SOLID-Prinzipien
- Design Patterns: Singleton, Factory, Builder, Strategy, Observer
- Git: Branching, Merge, Rebase, Pull Requests
- Grundlagen CI/CD
- Logging mit SLF4J und Logback
- Debugging

### Typische Interviewfragen

- Was ist der Unterschied zwischen Unit Test und Integration Test?
- Was macht Mockito?
- Was ist ein Mock?
- Was ist TDD?
- Was sind SOLID-Prinzipien?
- Was ist Dependency Injection?
- Was ist ein Design Pattern?
- Wie gehst du mit Code Reviews um?
- Wie debuggst du ein Problem in Produktion?

## Täglicher Ablauf

### Empfohlener Tagesrhythmus

- 45–60 Minuten Theorie
- 45–60 Minuten Coding oder Spring-Übung
- 20–30 Minuten Interviewfragen laut beantworten
- 10 Minuten Notizen und Wiederholung

### Wöchentlicher Ablauf

- Montag bis Mittwoch: Neues Thema lernen
- Donnerstag: Übungen und Mini-Projekt
- Freitag: Interviewfragen üben
- Samstag: Wiederholung und Mock Interview
- Sonntag: Pause oder lockere Wiederholung

## Mock Interview Fragen

### Java

- Erkläre OOP an einem praktischen Beispiel.
- Was ist Polymorphismus?
- Was ist der Unterschied zwischen Overloading und Overriding?
- Was ist Immutable?
- Wie funktioniert Garbage Collection?
- Was ist der Unterschied zwischen `HashMap` und `Hashtable`?
- Was ist ein Stream in Java?
- Was ist der Unterschied zwischen `map()` und `flatMap()`?

### Spring Boot

- Erkläre den Lebenszyklus eines Spring Boot Requests.
- Was passiert, wenn du eine REST-API aufrufst?
- Wie funktioniert Dependency Injection?
- Was ist ein Bean?
- Was ist der Unterschied zwischen `@Component` und `@Bean`?
- Wie würdest du eine REST-API strukturieren?
- Wie behandelt man Fehler in Spring Boot?
- Was ist `@Transactional` und wann verwendet man es?

### SQL

- Schreibe eine Abfrage, die alle Bestellungen eines Kunden zurückgibt.
- Schreibe eine Abfrage mit `JOIN` und `GROUP BY`.
- Was ist ein Index?
- Was ist Normalisierung?
- Was ist ACID?
- Was ist ein Deadlock?
- Was ist der Unterschied zwischen SQL und NoSQL?

### Microservices

- Was ist ein Microservice?
- Was sind Vor- und Nachteile von Microservices?
- Wie kommunizieren Services miteinander?
- Was ist ein API Gateway?
- Was ist ein Circuit Breaker?
- Wie würdest du eine Bestellung über mehrere Services hinweg abbilden?

### Message Brokers

- Was ist ein Message Broker?
- Warum verwendet man asynchrone Kommunikation?
- Was ist der Unterschied zwischen Kafka und RabbitMQ?
- Was ist ein Topic?
- Was ist eine Queue?
- Was ist eine Consumer Group?
- Was ist eine Dead Letter Queue?
- Wie stellst du sicher, dass Nachrichten nicht doppelt verarbeitet werden?

## Praktische Vorbereitung

### Baue ein kleines Referenzprojekt

Ein gutes Projekt für das Interview wäre:

- Spring Boot REST API
- PostgreSQL
- Spring Data JPA
- DTOs und Validation
- Exception Handling
- Unit- und Integrationstests
- Docker Compose
- Optional: Kafka oder RabbitMQ für eine Event-Notification

### Beispielidee

**Order Service**

- User kann Produkte bestellen.
- Order wird in PostgreSQL gespeichert.
- Bei neuer Bestellung wird ein Event gesendet.
- Ein anderer Service konsumiert das Event und sendet eine Benachrichtigung.

Das deckt fast alle Kernthemen der Stelle ab: Java, Spring Boot, Microservices, SQL, Message Brokers und Testing. [2][10]

## Wichtige Formulierungen fürs Interview

### Wenn du etwas nicht kennst

Sage nicht nur „ich weiß es nicht“.

Besser:

> „Das habe ich bisher nicht produktiv eingesetzt, aber ich würde es so verstehen: … Meine erste Hypothese wäre …“

### Wenn du über Message Brokers sprichst

> „Ich habe vor allem ein Grundverständnis von Message Brokers. Mir ist wichtig, dass sie asynchrone Kommunikation ermöglichen, Services entkoppeln und bei Ausfällen robuster machen. Kafka eignet sich besonders für hohe Datenmengen und Event Streaming, während RabbitMQ stärker auf Queues und Routing setzt.“

### Wenn du über Spring sprichst

> „Spring Boot reduziert Konfigurationsaufwand durch Auto-Configuration und Embedded Server. Für eine REST-API würde ich typischerweise Controller, Service, Repository und DTOs verwenden und Fehler zentral über einen `@RestControllerAdvice` behandeln.“

## Checkliste vor dem Interview

- Java Core wiederholt
- Spring Boot Projekt laufen lassen können
- SQL-Abfragen schreiben können
- Microservices erklären können
- Message Broker Grundlagen verstanden
- Eigene Projekte klar zusammenfassen können
- Deutsche und englische Antworten vorbereitet
- Fragen an das Team vorbereitet
- Laptop, IDE, Internet und Mikrofon getestet
- Ruhe und klare Struktur beim Erklären

## Wichtigster Tipp

Lerne nicht nur Definitionen. Übe, jede Antwort an einem kleinen Beispiel zu erklären.

Statt:

> „Spring Boot ist ein Framework.“

Besser:

> „Spring Boot ist ein Framework, das Spring vereinfacht. Es bietet Auto-Configuration, einen Embedded Server und Starter-Dependencies. Zum Beispiel kann ich mit wenigen Abhängigkeiten eine REST-API mit Tomcat, Jackson und einer Datenbankanbindung starten.“
