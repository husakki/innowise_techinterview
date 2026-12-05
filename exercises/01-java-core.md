# Block 1: Java Core & Concurrency (Sonntag – ca. 2 Stunden)

Fokus laut `plan_kurz.md`: `equals()`/`hashCode()`, Immutability, `HashMap<String, List<Order>>`, Stream API (`filter`, `sorted`, `groupingBy`, `flatMap`), `Optional`, `StringBuilder` und Multithreading-Grundlagen.

---

## Aufgaben im Code

### Aufgabe 1.1 – `equals()` und `hashCode()` (`User.java`)
- **Datei:** `src/main/java/com/innowise/prep/javacore/User.java`
- Implementiere `equals()` (mit Java 21 Pattern Matching `instanceof User other`) und `hashCode()` auf Basis der normalisierten E-Mail-Adresse.
- **Interview-Check:** Erkläre laut, warum `HashMap` bei fehlerhaftem `hashCode()` den Key nicht wiederfindet, obwohl `equals()` `true` liefert.

### Aufgabe 1.2 – Echte Immutability (`OrderSummary.java`)
- **Datei:** `src/main/java/com/innowise/prep/javacore/OrderSummary.java`
- Sorge im Compact Constructor des Java 21 Records mit `List.copyOf(items)` dafür, dass externe Änderungen an der Ursprungsliste die Bestellung nicht mehr verändern können.

### Aufgabe 1.3 – HashMap, Streams, `flatMap`, `Optional`, `StringBuilder` (`OrderStreamExercises.java`)
- **Datei:** `src/main/java/com/innowise/prep/javacore/OrderStreamExercises.java`
- Implementiere alle 6 Methoden:
  - `1.3a`: `groupOrdersByCustomer` (`Map<String, List<OrderSummary>>`)
  - `1.3b`: `filterAndSortByTotalDesc` (Filtern + absteigend sortieren)
  - `1.3c`: `calculateRevenueByStatus` (Gruppieren + Summieren mit `BigDecimal`)
  - `1.3d`: `extractAllDistinctProductNames` (`flatMap()` + `distinct()` + `sorted()`)
  - `1.3e`: `findHighestOrderForCustomer` (`Optional<OrderSummary>`)
  - `1.3f`: `buildOrderReport` (`StringBuilder` + Java 21 Switch Expression)

### Aufgabe 1.4 – Multithreading-Basics (`ConcurrencyExercises.java`)
- **Datei:** `src/main/java/com/innowise/prep/javacore/ConcurrencyExercises.java`
- `1.4a`: `SafeCounter` thread-safe machen (`synchronized` oder `AtomicInteger`).
- `1.4b`: `StoppableWorker` mit `volatile` absichern.
- `1.4c`: `transferSafely` ohne Deadlock (konsistente Lock-Reihenfolge über Account-ID).
- `1.4d`: `sumParallelTasks` mit `ExecutorService` (Java 21 `try-with-resources`, gerne auch `Executors.newVirtualThreadPerTaskExecutor()`).

---

## Tests ausführen

```bash
mvn test -Dtest=JavaCoreExercisesTest,ConcurrencyExercisesTest
```

## Laut erklären (Mock-Check nach dem Coden)
1. Unterschied zwischen `==` und `equals()`?
2. Unterschied zwischen `ArrayList` und `LinkedList`, sowie `HashMap` und `TreeMap`?
3. Unterschied zwischen `map()` und `flatMap()`?
4. Was garantiert `volatile` — und was garantiert es **nicht**?
