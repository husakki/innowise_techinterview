package com.innowise.prep.javacore;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Übung 1.3: Collections (HashMap), Stream API, Optional, StringBuilder & Java 21 Switch Expressions.
 *
 * Direkt aus plan_kurz.md (Sonntag Block 1):
 * - HashMap<String, List<Order>>
 * - Stream, der Bestellungen nach Status filtert, nach Betrag sortiert und gruppiert
 * - Unterschied zwischen map() und flatMap()
 * - Optional sauber verwenden
 * - String vs. StringBuilder
 */
public class OrderStreamExercises {

    /**
     * TODO (Aufgabe 1.3a):
     * Gruppiere alle Bestellungen nach customerEmail in eine Map<String, List<OrderSummary>>.
     * Tipp: Collectors.groupingBy(...) oder computeIfAbsent(...) mit HashMap.
     */
    public Map<String, List<OrderSummary>> groupOrdersByCustomer(List<OrderSummary> orders) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3a): groupOrdersByCustomer implementieren");
    }

    /**
     * TODO (Aufgabe 1.3b):
     * Filtere alle Bestellungen mit dem gegebenen OrderStatus und sortiere sie
     * absteigend nach totalAmount() (höchster Betrag zuerst).
     * Bei gleichem Betrag alphabetisch nach orderNumber sortieren.
     */
    public List<OrderSummary> filterAndSortByTotalDesc(List<OrderSummary> orders, OrderStatus status) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3b): filterAndSortByTotalDesc implementieren");
    }

    /**
     * TODO (Aufgabe 1.3c):
     * Berechne den Gesamtumsatz (Summe von totalAmount()) pro OrderStatus.
     * Beispiel: {PAID=249.50, SHIPPED=120.00}
     * Tipp: Collectors.groupingBy(..., Collectors.reducing(BigDecimal.ZERO, OrderSummary::totalAmount, BigDecimal::add))
     */
    public Map<OrderStatus, BigDecimal> calculateRevenueByStatus(List<OrderSummary> orders) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3c): calculateRevenueByStatus implementieren");
    }

    /**
     * TODO (Aufgabe 1.3d):
     * Typische Interviewfrage: map() vs. flatMap()!
     * Extrahiere alle eindeutigen Produktnamen aus ALLEN Bestellungen, alphabetisch sortiert.
     * Hinweis: Jede OrderSummary hat eine List<OrderItem> -> nutze flatMap(o -> o.items().stream()).
     */
    public List<String> extractAllDistinctProductNames(List<OrderSummary> orders) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3d): extractAllDistinctProductNames implementieren");
    }

    /**
     * TODO (Aufgabe 1.3e):
     * Finde die Bestellung mit dem höchsten Gesamtbetrag für eine bestimmte customerEmail.
     * Gib Optional.empty() zurück, wenn der Kunde keine Bestellungen hat (kein null!).
     */
    public Optional<OrderSummary> findHighestOrderForCustomer(List<OrderSummary> orders, String customerEmail) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3e): findHighestOrderForCustomer implementieren");
    }

    /**
     * TODO (Aufgabe 1.3f):
     * Erzeuge mit StringBuilder (nicht String-Konkatenation in einer Schleife!) einen mehrzeiligen Bericht.
     * Jede Zeile soll folgendes Format haben:
     * "<orderNumber> | <label> | <totalAmount> EUR"
     *
     * Nutze für <label> eine Java 21 Switch Expression auf order.status():
     * - NEW       -> "Neu"
     * - PAID      -> "Bezahlt"
     * - SHIPPED   -> "Versendet"
     * - CANCELLED -> "Storniert"
     *
     * Zeilen werden durch "\n" getrennt (kein abschließendes "\n" nach der letzten Zeile).
     */
    public String buildOrderReport(List<OrderSummary> orders) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.3f): buildOrderReport mit StringBuilder & Switch Expression implementieren");
    }
}
