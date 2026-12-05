# Crash-Plan: Interview am 08.12

## Ziel für die 2 Tage

Nicht alles perfekt lernen. Stattdessen:

- Java Core sicher erklären können
- Spring Boot REST-API und JPA verständlich beschreiben können
- SQL-Basics und typische Datenbankfragen beherrschen
- Microservices und Message Brokers auf Interview-Niveau erklären können
- Eigene Projekte klar und strukturiert präsentieren können

## Zeitplan

| Tag | Fokus | Ziel |
| --- | --- | --- |
| Sonntag | Java Core + Spring Boot + SQL | Kernwissen auffrischen und üben |
| Montag | Microservices + Message Brokers + Mock Interview | Lücken schließen und sicher auftreten |

Wenn du nur begrenzt Zeit hast, priorisiere immer: **Java → Spring Boot → SQL → Microservices → Message Brokers**.

---

# Sonntag

## Block 1: Java Core – 2 Stunden

### Must-know Themen

- OOP: Klassen, Objekte, Vererbung, Interfaces, abstrakte Klassen
- `equals()` und `hashCode()`
- `String`, `StringBuilder`, Immutability
- Exceptions: checked vs. unchecked
- Collections: `List`, `Set`, `Map`
- `ArrayList` vs. `LinkedList`
- `HashMap` vs. `TreeMap`
- Lambdas und Stream API
- Optional
- Multithreading: Thread, Runnable, ExecutorService, `synchronized`, `volatile`
- Garbage Collection: nur Grundverständnis

### Fragen, die du heute sicher beantworten können musst

- Was ist der Unterschied zwischen `==` und `equals()`?
- Warum braucht `HashMap` `hashCode()` und `equals()`?
- Was ist der Unterschied zwischen Interface und abstrakter Klasse?
- Was sind checked und unchecked Exceptions?
- Was ist Immutable?
- Was ist der Unterschied zwischen `ArrayList` und `LinkedList`?
- Was ist der Unterschied zwischen `HashMap` und `TreeMap`?
- Was macht `volatile`?
- Was ist ein Deadlock?
- Was ist der Unterschied zwischen `map()` und `flatMap()`?

### Übung

Schreibe oder erkläre laut:

- Eine Klasse `User` mit `equals()` und `hashCode()`
- Eine `HashMap<String, List<Order>>`
- Einen Stream, der Bestellungen nach Status filtert, nach Betrag sortiert und gruppiert

## Block 2: Spring Boot – 3 Stunden

Das ist dein wichtigster Block. Die Stelle verlangt ausdrücklich Spring Boot, Spring Data und Spring Cloud. [2][10]

### Must-know Themen

- Was ist Spring?
- Was ist Spring Boot?
- Dependency Injection
- Inversion of Control
- Beans und Application Context
- `@Component`, `@Service`, `@Repository`, `@RestController`
- Constructor Injection
- `@Autowired`
- `@Configuration` und `@Bean`
- `application.properties` und Profiles
- REST API: `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- `@PathVariable`, `@RequestParam`, `@RequestBody`
- DTOs
- Validation mit `@Valid`
- Exception Handling mit `@RestControllerAdvice`
- Spring Data JPA
- Entities und Repositories
- `@Transactional`
- Lazy vs. Eager Loading
- N+1 Problem
- Spring Cloud: nur Konzepte

### Fragen, die du sicher beantworten können musst

- Was ist der Unterschied zwischen Spring und Spring Boot?
- Was ist Dependency Injection?
- Was ist eine Bean?
- Was ist der Spring Application Context?
- Was ist der Unterschied zwischen `@Component`, `@Service` und `@Repository`?
- Was ist der Unterschied zwischen `@Controller` und `@RestController`?
- Was ist der Unterschied zwischen `@PathVariable`, `@RequestParam` und `@RequestBody`?
- Was macht `@Transactional`?
- Was ist Lazy Loading?
- Was ist das N+1-Problem?
- Wie behandelt man Exceptions in Spring Boot?
- Was ist der Unterschied zwischen JPA, Hibernate und Spring Data JPA?
- Was ist Constructor Injection und warum wird sie bevorzugt?

Spring-Boot-Interviews fragen häufig Dependency Injection, Auto-Configuration, REST, JPA, Transaktionen, Exception Handling und Testing. [23][28]

### Mini-Wiederholung

Erkläre laut den Ablauf eines Requests:

1. Client ruft `POST /orders` auf.
2. Controller empfängt Request Body als DTO.
3. Validation prüft Eingabedaten.
4. Service enthält Business-Logik.
5. Repository speichert über JPA in der Datenbank.
6. Service gibt DTO zurück.
7. Controller liefert HTTP-Status und Response Body.
8. Bei Fehler greift Exception Handler.

Wenn du diesen Ablauf flüssig erklären kannst, bist du für einen großen Teil des Spring-Teils gut vorbereitet.

## Block 3: SQL – 2 Stunden

### Must-know SQL

- `SELECT`, `WHERE`, `ORDER BY`, `LIMIT`
- `INSERT`, `UPDATE`, `DELETE`
- `GROUP BY`, `HAVING`
- `JOIN`: vor allem `INNER JOIN` und `LEFT JOIN`
- Aggregatfunktionen
- Subqueries
- Primary Key, Foreign Key
- Indexe
- Normalisierung
- Transaktionen
- ACID
- Isolation Levels: nur Grundverständnis

### SQL-Fragen, die du sicher beantworten können musst

- Was ist der Unterschied zwischen `INNER JOIN` und `LEFT JOIN`?
- Was ist der Unterschied zwischen `WHERE` und `HAVING`?
- Was ist ein Index?
- Wann ist ein Index sinnvoll?
- Was ist Normalisierung?
- Was ist ACID?
- Was ist eine Transaktion?
- Was ist der Unterschied zwischen `COMMIT` und `ROLLBACK`?
- Was ist ein Deadlock?
- Was ist der Unterschied zwischen SQL und NoSQL?

Joins, Indexe, Transaktionen, Normalisierung und NoSQL gehören zu den häufigen SQL-Interviewthemen. [21][25]

### SQL-Übungen

Gegeben seien:

- `users(id, name, email)`
- `orders(id, user_id, total, created_at)`
- `order_items(id, order_id, product_id, quantity, price)`
- `products(id, name, price)`

Schreibe Abfragen für:

1. Alle Bestellungen eines bestimmten Users.
2. Anzahl Bestellungen pro User, inklusive User ohne Bestellungen.
3. Gesamtumsatz pro Monat.
4. Die drei meistverkauften Produkte.
5. Produkte, die noch nie bestellt wurden.
6. User mit mehr als drei Bestellungen.

## Block 4: Eigene Projekte – 1 Stunde

Bereite für jedes Projekt eine kurze Struktur vor:

- Was war das Ziel?
- Welchen Teil hast du gebaut?
- Welche Technologien wurden verwendet?
- Welche Probleme gab es?
- Was würdest du heute anders machen?

Nutze diese Struktur:

> „In meinem Projekt habe ich … gebaut. Ich habe Spring Boot für die REST-API verwendet, Spring Data JPA für den Datenbankzugriff und … für …. Eine interessante Herausforderung war …, die ich gelöst habe durch …“

---

# Montag

## Block 1: Microservices – 1,5 Stunden

### Must-know Themen

- Monolith vs. Microservices
- Vorteile und Nachteile
- REST-Kommunikation
- API Gateway
- Service Discovery
- Load Balancing
- Config Server
- Circuit Breaker
- Datenbank pro Service
- Event-driven Architecture
- Idempotenz
- Resilience: Timeout, Retry, Fallback

### Fragen

- Was ist ein Microservice?
- Was sind Vorteile von Microservices?
- Was sind Nachteile von Microservices?
- Wie kommunizieren Microservices?
- Was ist ein API Gateway?
- Was ist Service Discovery?
- Was ist ein Circuit Breaker?
- Was ist Idempotenz?
- Wie würdest du eine Bestellfunktion über mehrere Services designen?

## Block 2: Message Brokers – 1,5 Stunden

Du musst hier kein Experte werden. Lerne die Konzepte so, dass du ruhig erklären kannst, wann man sie verwendet und wie sie sich unterscheiden.

### Grundkonzepte

- Producer
- Consumer
- Broker
- Queue
- Topic
- Asynchrone Kommunikation
- Event-driven Architecture
- Acknowledgement
- Retry
- Dead Letter Queue
- At-least-once Delivery
- Idempotenz

### Kafka

- Topic
- Partition
- Offset
- Consumer Group
- Producer und Consumer
- Warum Kafka für hohe Datenmengen gut ist

### RabbitMQ

- Exchange
- Queue
- Binding
- Routing Key
- Acknowledgement
- Dead Letter Queue

### ActiveMQ

- JMS-basiert
- Queues und Topics
- Ähnelt RabbitMQ konzeptionell stärker als Kafka

### Fragen

- Was ist ein Message Broker?
- Warum verwendet man Message Brokers?
- Was ist der Unterschied zwischen synchroner und asynchroner Kommunikation?
- Was ist der Unterschied zwischen Kafka und RabbitMQ?
- Was ist ein Topic?
- Was ist eine Queue?
- Was ist eine Consumer Group?
- Was ist eine Dead Letter Queue?
- Was bedeutet At-least-once Delivery?
- Wie verhindert man doppelte Verarbeitung?

## Block 3: Mock Interview – 2 Stunden

Sprich die Antworten laut aus. Nicht nur lesen.

### Java

- Erkläre OOP.
- Was ist Polymorphismus?
- Was ist Overloading und Overriding?
- Was ist Immutable?
- Was ist Garbage Collection?
- Was ist der Unterschied zwischen `HashMap` und `Hashtable`?
- Was ist ein Stream?
- Was ist der Unterschied zwischen `map()` und `flatMap()`?

### Spring Boot

- Erkläre den Lebenszyklus eines HTTP-Requests in Spring Boot.
- Was ist Dependency Injection?
- Was ist eine Bean?
- Was ist der Unterschied zwischen `@Component` und `@Bean`?
- Wie würdest du eine REST-API strukturieren?
- Wie behandelst du Fehler?
- Was ist `@Transactional`?
- Was ist das N+1-Problem?

### SQL

- Schreibe eine Abfrage mit `JOIN` und `GROUP BY`.
- Was ist ein Index?
- Was ist ACID?
- Was ist Normalisierung?
- Was ist der Unterschied zwischen SQL und NoSQL?

### Microservices

- Was ist ein Microservice?
- Was sind Vor- und Nachteile?
- Wie kommunizieren Services?
- Was ist ein API Gateway?
- Was ist ein Circuit Breaker?

### Message Brokers

- Was ist ein Message Broker?
- Warum asynchrone Kommunikation?
- Kafka vs. RabbitMQ?
- Was ist eine Consumer Group?
- Was ist eine Dead Letter Queue?

## Block 4: Letzte Vorbereitung – 1 Stunde

- Eigene Projekte noch einmal kurz zusammenfassen
- Java-, Spring-, SQL- und Architekturfragen laut beantworten
- Fragen an das Team vorbereiten
- Technisches Setup testen
- Früh schlafen, nicht mehr neue Themen reinziehen

## Notfall-Version

Falls du am Montag nur 3 Stunden hast:

1. Spring Boot: 75 Minuten  
2. SQL: 45 Minuten  
3. Microservices + Message Brokers: 45 Minuten  
4. Mock Interview: 15 Minuten  

## Die wichtigsten 15 Fragen

Wenn du nur eine kleine Liste lernen kannst, dann diese:

1. Was ist der Unterschied zwischen `==` und `equals()`?
2. Warum braucht `HashMap` `hashCode()` und `equals()`?
3. Was ist der Unterschied zwischen Interface und abstrakter Klasse?
4. Was ist Dependency Injection?
5. Was ist der Unterschied zwischen Spring und Spring Boot?
6. Was ist der Unterschied zwischen `@Component`, `@Service` und `@Repository`?
7. Was ist der Unterschied zwischen `@Controller` und `@RestController`?
8. Was macht `@Transactional`?
9. Was ist das N+1-Problem?
10. Wie behandelt man Exceptions in Spring Boot?
11. Was ist der Unterschied zwischen `INNER JOIN` und `LEFT JOIN`?
12. Was ist ein Index?
13. Was ist ACID?
14. Was ist ein Microservice?
15. Was ist der Unterschied zwischen Kafka und RabbitMQ?

## Antwortformel

Für jede technische Frage:

1. Definition kurz geben
2. Beispiel nennen
3. Vorteil oder Nachteil erklären
4. Praktische Erfahrung verbinden

Beispiel:

> „Ein Index ist eine Datenstruktur, die das Auffinden von Daten beschleunigt. Zum Beispiel würde ein Index auf `user_id` in der Tabelle `orders` Abfragen wie `WHERE user_id = 123` schneller machen. Der Nachteil ist, dass Schreiboperationen etwas langsamer werden können, weil der Index mitgepflegt werden muss.“

## Wichtigster Tipp

Lerne nicht alles. Beherrsche die Kernthemen sicher und erkläre sie ruhig mit Beispielen. Bei Message Brokers reicht es völlig, die Grundidee, Unterschiede und typische Begriffe zu kennen.
