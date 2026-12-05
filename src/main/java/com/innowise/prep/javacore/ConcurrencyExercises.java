package com.innowise.prep.javacore;

import java.util.List;
import java.util.concurrent.Callable;

/**
 * Übung 1.4: Multithreading Basics (ExecutorService, synchronized, volatile, Deadlock-Vermeidung).
 *
 * Kontext aus plan_kurz.md:
 * - Was macht volatile? (Sichtbarkeit zwischen Threads, verhindert Caching in CPU-Registern, garantiert aber KEINE Atomarität!)
 * - Was ist ein Deadlock? (Zwei Threads halten jeweils ein Lock und warten zyklisch auf das Lock des anderen)
 * - ExecutorService in Java 21 implementiert AutoCloseable -> nutzbar mit try-with-resources!
 */
public class ConcurrencyExercises {

    /**
     * TODO (Aufgabe 1.4a):
     * Dieser Zähler ist NICHT thread-safe (Race Condition bei count++).
     * Mache increment() und getValue() thread-safe (z. B. mit synchronized oder AtomicInteger).
     */
    public static class SafeCounter {
        private int count = 0;

        public void increment() {
            // TODO (Aufgabe 1.4a): Thread-safe machen!
            count++;
        }

        public int getValue() {
            return count;
        }
    }

    /**
     * TODO (Aufgabe 1.4b):
     * Sichtbarkeit zwischen Threads mit 'volatile'.
     * Ein Worker-Thread prüft running in einer Schleife, während der Main-Thread stop() aufruft.
     * Ergänze das fehlende Schlüsselwort am Feld 'running'.
     */
    public static class StoppableWorker {
        // TODO (Aufgabe 1.4b): Warum kann ein anderer Thread Änderungen ohne 'volatile' eventuell nie sehen?
        private boolean running = true;

        public void stop() {
            this.running = false;
        }

        public boolean isRunning() {
            return running;
        }
    }

    /**
     * Einfaches Bankkonto für die Deadlock-Übung.
     */
    public static class BankAccount {
        private final long id;
        private long balance;

        public BankAccount(long id, long initialBalance) {
            this.id = id;
            this.balance = initialBalance;
        }

        public long getId() {
            return id;
        }

        public long getBalance() {
            return balance;
        }

        public void debit(long amount) {
            this.balance -= amount;
        }

        public void credit(long amount) {
            this.balance += amount;
        }
    }

    /**
     * TODO (Aufgabe 1.4c): Deadlock-freie Überweisung!
     * Wenn Thread 1 transfer(A, B, 10) und Thread 2 gleichzeitig transfer(B, A, 10) ausführt,
     * führt naives `synchronized (from) { synchronized (to) { ... } }` zu einem Deadlock!
     *
     * Lösung (Lock Ordering):
     * Sperre die Konten immer in konsistenter Reihenfolge anhand ihrer ID:
     * firstLock = from.getId() < to.getId() ? from : to
     * secondLock = from.getId() < to.getId() ? to : from
     * Bei gleicher ID (from == to) nichts tun.
     */
    public void transferSafely(BankAccount from, BankAccount to, long amount) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.4c): Deadlock-freies Lock Ordering implementieren");
    }

    /**
     * TODO (Aufgabe 1.4d):
     * Führe alle übergebenen Aufgaben parallel mit einem ExecutorService aus (z. B. Executors.newFixedThreadPool(4)
     * oder Java 21 Executors.newVirtualThreadPerTaskExecutor()) und gib die Summe aller Ergebnisse zurück.
     * Nutze in Java 21 try-with-resources für den ExecutorService!
     */
    public int sumParallelTasks(List<Callable<Integer>> tasks) throws Exception {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.4d): Parallele Ausführung mit ExecutorService implementieren");
    }
}
